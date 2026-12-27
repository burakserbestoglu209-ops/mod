package com.ruhdas;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** A player's spirits, stored in the player's persistent data (kept after death). */
public final class Party {
    public static final int MAX = 30;
    private static final Map<UUID, RuhEntity> OUT = new HashMap<>();
    private static final Map<UUID, Integer> OUT_INDEX = new HashMap<>();

    public static CompoundTag data(Player player) {
        CompoundTag root = player.getPersistentData();
        if (!root.contains(Player.PERSISTED_NBT_TAG)) {
            root.put(Player.PERSISTED_NBT_TAG, new CompoundTag());
        }
        CompoundTag persisted = root.getCompound(Player.PERSISTED_NBT_TAG);
        if (!persisted.contains(RuhdasMod.ID)) {
            persisted.put(RuhdasMod.ID, new CompoundTag());
        }
        return persisted.getCompound(RuhdasMod.ID);
    }

    public static ListTag list(Player player) {
        CompoundTag data = data(player);
        if (!data.contains("party")) {
            data.put("party", new ListTag());
        }
        return data.getList("party", Tag.TAG_COMPOUND);
    }

    public static void add(ServerPlayer player, Species species, int level, float health) {
        CompoundTag member = new CompoundTag();
        member.putString("s", species.id);
        member.putInt("lv", level);
        member.putInt("xp", 0);
        member.putFloat("hp", health);
        list(player).add(member);
        sync(player);
    }

    public static RuhEntity active(ServerPlayer player) {
        RuhEntity out = OUT.get(player.getUUID());
        if (out != null && (out.isRemoved() || out.level() != player.level())) {
            if (!out.isRemoved()) {
                out.discard();
            }
            OUT.remove(player.getUUID());
            OUT_INDEX.remove(player.getUUID());
            return null;
        }
        return out;
    }

    public static int activeIndex(ServerPlayer player) {
        return active(player) == null ? -1 : OUT_INDEX.getOrDefault(player.getUUID(), -1);
    }

    /** The R key: recall the chosen spirit if it is out, otherwise swap it in. */
    public static void toggle(ServerPlayer player, int index) {
        if (index < 0 || index >= list(player).size() || Battle.in(player)) {
            return;
        }
        data(player).putInt("sel", index);
        boolean same = activeIndex(player) == index;
        recall(player);
        if (!same) {
            summon(player, index);
        }
        sync(player);
    }

    public static RuhEntity summon(ServerPlayer player, int index) {
        CompoundTag member = list(player).getCompound(index);
        if (member.getFloat("hp") <= 0.0F) {
            player.displayClientMessage(Component.literal("Bu ruh arkadaşı bayıldı, biraz dinlenmesi gerek."), true);
            return null;
        }
        Species species = Species.byId(member.getString("s"));
        ServerLevel level = player.serverLevel();
        RuhEntity spirit = species.type().create(level);
        if (spirit == null) {
            return null;
        }
        Vec3 look = player.getLookAngle();
        Vec3 spot = player.position().add(new Vec3(look.x, 0.0D, look.z).normalize().scale(2.5D));
        spirit.moveTo(spot.x, spot.y, spot.z, player.getYRot() + 180.0F, 0.0F);
        if (!level.noCollision(spirit)) {
            spirit.moveTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), 0.0F);
        }
        spirit.makeCompanion(player);
        spirit.setup(member.getInt("lv"), member.getFloat("hp"));
        level.addFreshEntity(spirit);

        KapsulEntity capsule = new KapsulEntity(level, player);
        capsule.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 0.6F, 0.0F);
        level.addFreshEntity(capsule);
        level.sendParticles(ParticleTypes.POOF, spirit.getX(), spirit.getY() + 0.5D, spirit.getZ(), 20, 0.3D, 0.3D, 0.3D, 0.02D);
        level.playSound(null, spirit.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.0F, 1.4F);

        OUT.put(player.getUUID(), spirit);
        OUT_INDEX.put(player.getUUID(), index);
        return spirit;
    }

    public static void recall(ServerPlayer player) {
        int index = activeIndex(player);
        RuhEntity spirit = OUT.remove(player.getUUID());
        OUT_INDEX.remove(player.getUUID());
        if (spirit == null || spirit.isRemoved()) {
            return;
        }
        if (index >= 0 && index < list(player).size()) {
            list(player).getCompound(index).putFloat("hp", spirit.getHealth());
        }
        player.serverLevel().sendParticles(ParticleTypes.POOF, spirit.getX(), spirit.getY() + 0.5D, spirit.getZ(),
                15, 0.3D, 0.3D, 0.3D, 0.02D);
        spirit.discard();
    }

    /** The selected spirit if it can fight, otherwise the first one that can; -1 if none. */
    public static int firstHealthy(ServerPlayer player) {
        ListTag list = list(player);
        int selected = data(player).getInt("sel");
        if (selected < list.size() && list.getCompound(selected).getFloat("hp") > 0.0F) {
            return selected;
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.getCompound(i).getFloat("hp") > 0.0F) {
                return i;
            }
        }
        return -1;
    }

    /** Spirits resting in their capsules slowly recover. */
    public static void rest(ServerPlayer player) {
        ListTag list = list(player);
        int out = activeIndex(player);
        boolean changed = false;
        for (int i = 0; i < list.size(); i++) {
            CompoundTag member = list.getCompound(i);
            float max = Species.byId(member.getString("s")).maxHp(member.getInt("lv"));
            float health = member.getFloat("hp");
            if (i != out && health < max) {
                member.putFloat("hp", Math.min(max, health + max * 0.1F));
                changed = true;
            }
        }
        if (changed) {
            sync(player);
        }
    }

    public static void sync(ServerPlayer player) {
        CompoundTag message = new CompoundTag();
        message.putString("t", "party");
        message.put("party", list(player).copy());
        message.putInt("sel", data(player).getInt("sel"));
        message.putInt("out", activeIndex(player));
        Net.toClient(player, message);
    }

    public static void clear() {
        OUT.clear();
        OUT_INDEX.clear();
    }
}
