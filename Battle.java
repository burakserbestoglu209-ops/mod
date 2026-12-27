package com.ruhdas;

import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

/** A turn based fight between the player's spirit and a wild one. The server owns all of it. */
public final class Battle {
    private enum Phase { WAIT, MINE, THEIRS, CAPSULE, OVER }

    private static final Map<UUID, Battle> ALL = new HashMap<>();
    private static final Random RANDOM = new Random();

    private final ServerPlayer player;
    private final RuhEntity mine;
    private final RuhEntity wild;
    private final int index;
    private Phase phase = Phase.WAIT;
    private int timer;
    private Move move;
    private Vec3 mineHome;
    private Vec3 wildHome;
    private String message = "";
    private String detail = "";

    private Battle(ServerPlayer player, RuhEntity mine, RuhEntity wild, int index) {
        this.player = player;
        this.mine = mine;
        this.wild = wild;
        this.index = index;
    }

    public static boolean in(ServerPlayer player) {
        return ALL.containsKey(player.getUUID());
    }

    public static void tryStart(ServerPlayer player, RuhEntity wild) {
        if (in(player) || wild.isCompanion() || wild.isBattling() || !wild.isAlive() || wild.ruhLevel() == 0) {
            return;
        }
        if (Party.list(player).isEmpty()) {
            Party.sync(player);
            return;
        }
        RuhEntity mine = Party.active(player);
        if (mine == null) {
            int healthy = Party.firstHealthy(player);
            if (healthy < 0) {
                player.displayClientMessage(Component.literal("Savaşabilecek sağlıklı ruh arkadaşın yok."), true);
                return;
            }
            mine = Party.summon(player, healthy);
        }
        if (mine == null || !mine.isAlive()) {
            return;
        }
        Battle battle = new Battle(player, mine, wild, Party.activeIndex(player));
        battle.arrange();
        ALL.put(player.getUUID(), battle);
        battle.message = "Vahşi " + wild.species().title + " ile savaş başladı!";
        battle.detail = "Ne yapacaksın?";
        Party.sync(player);
        battle.send();
    }

    private void arrange() {
        Vec3 away = player.position().subtract(wild.position());
        Vec3 direction = new Vec3(away.x, 0.0D, away.z).normalize();
        Vec3 spot = wild.position().add(direction.scale(3.0D));
        if (player.level().noCollision(mine, mine.getBoundingBox().move(spot.subtract(mine.position())))) {
            mine.teleportTo(spot.x, spot.y, spot.z);
        }
        mine.setBattling(true);
        wild.setBattling(true);
        face(mine, wild);
        face(wild, mine);
        mineHome = mine.position();
        wildHome = wild.position();
    }

    private static void face(RuhEntity from, RuhEntity to) {
        float yaw = (float) (Mth.atan2(to.getZ() - from.getZ(), to.getX() - from.getX()) * Mth.RAD_TO_DEG) - 90.0F;
        from.setYRot(yaw);
        from.setYHeadRot(yaw);
        from.setYBodyRot(yaw);
    }

    /** choice: 2 = move, 3 = throw capsule, 4 = run */
    public static void action(ServerPlayer player, int choice, int argument) {
        Battle battle = ALL.get(player.getUUID());
        if (battle == null) {
            return;
        }
        if (choice == 4) {
            battle.end();
        } else if (battle.phase != Phase.WAIT) {
            return;
        } else if (choice == 2 && argument >= 0 && argument < 4) {
            battle.startMove(Phase.MINE, battle.mine, battle.mine.species().moves[argument]);
        } else if (choice == 3) {
            battle.throwCapsule();
        }
    }

    private void startMove(Phase next, RuhEntity user, Move chosen) {
        phase = next;
        timer = 0;
        move = chosen;
        message = user.species().title + ", " + chosen.name() + " kullandı!";
        detail = "";
        sound(user, soundOf(chosen.element()), 1.0F);
        send();
    }

    private void throwCapsule() {
        if (Party.list(player).size() >= Party.MAX) {
            detail = "Ekibin dolu!";
            send();
            return;
        }
        phase = Phase.CAPSULE;
        timer = 0;
        message = "Kapsül fırlatıldı!";
        detail = "";
        ServerLevel level = player.serverLevel();
        KapsulEntity capsule = new KapsulEntity(level, player);
        Vec3 aim = wild.position().add(0.0D, 0.5D, 0.0D).subtract(capsule.position());
        capsule.shoot(aim.x, aim.y + aim.horizontalDistance() * 0.08D, aim.z, 0.9F, 0.0F);
        level.addFreshEntity(capsule);
        send();
    }

    public static void tickAll() {
        for (Battle battle : new ArrayList<>(ALL.values())) {
            battle.tick();
        }
    }

    private void tick() {
        timer++;
        if (phase == Phase.OVER) {
            if (timer >= 40) {
                end();
            }
            return;
        }
        if (!player.isAlive() || player.hasDisconnected() || mine.isRemoved() || wild.isRemoved()
                || mine.level() != player.level() || player.distanceTo(wild) > 32.0F) {
            end();
            return;
        }
        if (phase == Phase.MINE) {
            animate(mine, wild, mineHome, wildHome);
            if (timer >= 24) {
                resolve(mine, wild);
            }
        } else if (phase == Phase.THEIRS) {
            animate(wild, mine, wildHome, mineHome);
            if (timer >= 24) {
                resolve(wild, mine);
            }
        } else if (phase == Phase.CAPSULE) {
            tickCapsule();
        }
    }

    private void tickCapsule() {
        ServerLevel level = player.serverLevel();
        if (timer == 12) {
            wild.setInvisible(true);
            wild.setCustomNameVisible(false);
            sound(wild, SoundEvents.AMETHYST_BLOCK_CHIME, 0.8F);
        }
        if (timer > 12 && timer % 4 == 0) {
            level.sendParticles(ParticleTypes.END_ROD, wild.getX(), wild.getY() + 0.4D, wild.getZ(), 8, 0.2D, 0.2D, 0.2D, 0.02D);
        }
        if (timer < 40) {
            return;
        }
        double missing = 1.0D - wild.getHealth() / wild.getMaxHealth();
        if (RANDOM.nextDouble() < Math.min(0.95D, 0.2D + 0.75D * missing)) {
            level.sendParticles(ParticleTypes.TOTEM_OF_UNDYING, wild.getX(), wild.getY() + 0.5D, wild.getZ(), 30, 0.3D, 0.4D, 0.3D, 0.2D);
            sound(mine, SoundEvents.PLAYER_LEVELUP, 1.2F);
            Party.add(player, wild.species(), wild.ruhLevel(), wild.getHealth());
            message = wild.species().title + " artık senin ruh arkadaşın!";
            detail = "Ekibine katıldı.";
            wild.discard();
            finish();
        } else {
            wild.setInvisible(false);
            wild.setCustomNameVisible(true);
            startMove(Phase.THEIRS, wild, pickWildMove());
            detail = "Kapsülden kaçtı!";
            send();
        }
    }

    private Move pickWildMove() {
        Move[] moves = wild.species().moves;
        Move chosen = moves[RANDOM.nextInt(moves.length)];
        if (chosen.kind() == Move.Kind.HEAL && wild.getHealth() > wild.getMaxHealth() * 0.6F) {
            chosen = moves[0];
        }
        return chosen;
    }

    private void resolve(RuhEntity user, RuhEntity target) {
        mine.teleportTo(mineHome.x, mineHome.y, mineHome.z);
        wild.teleportTo(wildHome.x, wildHome.y, wildHome.z);
        ServerLevel level = player.serverLevel();
        String result = "";
        if (move.kind() == Move.Kind.HEAL) {
            user.heal(user.getMaxHealth() * 0.3F);
            result = user.species().title + " can tazeledi!";
        } else if (RANDOM.nextInt(100) >= move.accuracy()) {
            result = "Iskaladı!";
        } else {
            Species attacker = user.species();
            Species defender = target.species();
            double attack = attacker.attack + user.ruhLevel();
            double defense = defender.defense + target.ruhLevel();
            double damage = (2.0D * user.ruhLevel() / 5.0D + 2.0D) * move.power() * attack / defense / 18.0D + 2.0D;
            if (move.element() == attacker.primary || move.element() == attacker.secondary) {
                damage *= 1.25D;
            }
            double effect = move.element().against(defender.primary) * move.element().against(defender.secondary);
            damage *= effect * (0.85D + RANDOM.nextDouble() * 0.15D);
            int dealt = (int) Math.max(1.0D, Math.round(damage));
            target.setHealth(Math.max(0.0F, target.getHealth() - dealt));
            level.sendParticles(ParticleTypes.DAMAGE_INDICATOR, target.getX(), target.getY() + 0.6D, target.getZ(), 8, 0.2D, 0.2D, 0.2D, 0.1D);
            result = dealt + " hasar" + (effect > 1.0D ? " · Süper etkili!" : effect < 1.0D ? " · Pek etkili değil..." : "");
        }
        saveHealth();
        detail = result;
        if (wild.getHealth() <= 0.0F) {
            message = "Vahşi " + wild.species().title + " bayıldı!";
            reward();
            finish();
        } else if (mine.getHealth() <= 0.0F) {
            message = mine.species().title + " bayıldı!";
            finish();
        } else if (phase == Phase.MINE) {
            startMove(Phase.THEIRS, wild, pickWildMove());
            detail = result;
            send();
        } else {
            phase = Phase.WAIT;
            Party.sync(player);
            send();
        }
    }

    private void saveHealth() {
        if (index >= 0 && index < Party.list(player).size()) {
            Party.list(player).getCompound(index).putFloat("hp", mine.getHealth());
        }
    }

    private void reward() {
        if (index < 0 || index >= Party.list(player).size()) {
            return;
        }
        CompoundTag member = Party.list(player).getCompound(index);
        int level = member.getInt("lv");
        int gained = wild.ruhLevel() * 6 + 4;
        int xp = member.getInt("xp") + gained;
        detail = "+" + gained + " deneyim";
        boolean levelled = false;
        while (level < 50 && xp >= level * 10) {
            xp -= level * 10;
            level++;
            levelled = true;
        }
        member.putInt("xp", xp);
        member.putInt("lv", level);
        if (levelled) {
            mine.setup(level, mine.getHealth() + 3.0F);
            member.putFloat("hp", mine.getHealth());
            detail += " · Seviye " + level + " oldu!";
        }
    }

    private void finish() {
        phase = Phase.OVER;
        timer = 0;
        Party.sync(player);
        send();
    }

    private void end() {
        ALL.remove(player.getUUID());
        if (!mine.isRemoved()) {
            mine.setBattling(false);
        }
        if (!wild.isRemoved()) {
            wild.setBattling(false);
            wild.setInvisible(false);
            wild.setCustomNameVisible(true);
        }
        CompoundTag tag = new CompoundTag();
        tag.putString("t", "end");
        Net.toClient(player, tag);
        Party.sync(player);
    }

    public static void stop(ServerPlayer player) {
        Battle battle = ALL.get(player.getUUID());
        if (battle != null) {
            battle.end();
        }
    }

    public static void clear() {
        ALL.clear();
    }

    private void send() {
        CompoundTag tag = new CompoundTag();
        tag.putString("t", "battle");
        side(tag, "m", mine);
        side(tag, "w", wild);
        tag.putString("msg", message);
        tag.putString("detail", detail);
        tag.putBoolean("wait", phase == Phase.WAIT);
        Net.toClient(player, tag);
    }

    private static void side(CompoundTag tag, String key, RuhEntity spirit) {
        CompoundTag side = new CompoundTag();
        side.putString("s", spirit.species().id);
        side.putInt("lv", spirit.ruhLevel());
        side.putFloat("hp", spirit.getHealth());
        side.putFloat("max", spirit.getMaxHealth());
        tag.put(key, side);
    }

    // ---------------------------------------------------------------- effects

    private void sound(RuhEntity at, SoundEvent event, float pitch) {
        player.serverLevel().playSound(null, at.blockPosition(), event, SoundSource.NEUTRAL, 0.8F, pitch);
    }

    private static SoundEvent soundOf(Element element) {
        switch (element) {
            case ATES: return SoundEvents.BLAZE_SHOOT;
            case SU: return SoundEvents.GENERIC_SPLASH;
            case BUZ: return SoundEvents.GLASS_BREAK;
            case ELEKTRIK: return SoundEvents.LIGHTNING_BOLT_IMPACT;
            case TOPRAK: return SoundEvents.GENERIC_EXPLODE;
            case DOGA: return SoundEvents.GRASS_BREAK;
            case HAVA: return SoundEvents.PHANTOM_FLAP;
            case GOLGE: return SoundEvents.ILLUSIONER_CAST_SPELL;
            case ISIK: return SoundEvents.AMETHYST_BLOCK_CHIME;
            default: return SoundEvents.PLAYER_ATTACK_SWEEP;
        }
    }

    private static ParticleOptions particleOf(Element element) {
        switch (element) {
            case ATES: return ParticleTypes.FLAME;
            case SU: return ParticleTypes.SPLASH;
            case BUZ: return ParticleTypes.SNOWFLAKE;
            case ELEKTRIK: return ParticleTypes.ELECTRIC_SPARK;
            case TOPRAK: return new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState());
            case DOGA: return ParticleTypes.HAPPY_VILLAGER;
            case HAVA: return ParticleTypes.CLOUD;
            case GOLGE: return ParticleTypes.WITCH;
            case ISIK: return ParticleTypes.END_ROD;
            default: return ParticleTypes.CRIT;
        }
    }

    private void puff(ParticleOptions particle, Vec3 at, int count, double spread) {
        player.serverLevel().sendParticles(particle, at.x, at.y, at.z, count, spread, spread, spread, 0.01D);
    }

    private void animate(RuhEntity user, RuhEntity target, Vec3 userHome, Vec3 targetHome) {
        int t = timer;
        Vec3 from = userHome.add(0.0D, user.getBbHeight() * 0.7D, 0.0D);
        Vec3 to = targetHome.add(0.0D, target.getBbHeight() * 0.5D, 0.0D);
        ParticleOptions particle = particleOf(move.element());
        int c = move.element().color;
        ParticleOptions dust = new DustParticleOptions(
                new Vector3f((c >> 16 & 255) / 255.0F, (c >> 8 & 255) / 255.0F, (c & 255) / 255.0F), 1.3F);
        switch (move.kind()) {
            case MELEE: {
                double reach = Math.max(0.0D, Math.sin(Math.PI * Math.min(t, 20) / 20.0D)) * 0.75D;
                Vec3 p = userHome.lerp(targetHome, reach);
                user.teleportTo(p.x, p.y, p.z);
                if (t == 10) {
                    puff(ParticleTypes.CRIT, to, 25, 0.3D);
                    puff(dust, to, 20, 0.35D);
                }
                break;
            }
            case PROJECTILE: {
                if (t <= 16) {
                    Vec3 p = from.lerp(to, t / 16.0D).add(0.0D, Math.sin(Math.PI * t / 16.0D) * 0.7D, 0.0D);
                    puff(particle, p, 8, 0.1D);
                    puff(dust, p, 8, 0.12D);
                }
                if (t == 16) {
                    puff(particle, to, 40, 0.4D);
                }
                break;
            }
            case BREATH: {
                if (t <= 18) {
                    for (int i = 0; i < 12; i++) {
                        double f = RANDOM.nextDouble() * Math.min(1.0D, t / 8.0D);
                        puff(i % 2 == 0 ? particle : dust, from.lerp(to, f), 1, 0.05D + 0.25D * f);
                    }
                }
                break;
            }
            case BOLT: {
                if (t % 5 == 0 && t <= 20) {
                    for (double y = 4.0D; y >= 0.0D; y -= 0.25D) {
                        Vec3 p = to.add((RANDOM.nextDouble() - 0.5D) * 0.4D, y, (RANDOM.nextDouble() - 0.5D) * 0.4D);
                        puff(particle, p, 1, 0.02D);
                        puff(dust, p, 1, 0.02D);
                    }
                }
                break;
            }
            case BURST: {
                if (t <= 18 && t % 2 == 0) {
                    double radius = 0.3D + t * 0.07D;
                    for (int i = 0; i < 18; i++) {
                        double angle = i * Math.PI / 9.0D + t * 0.2D;
                        Vec3 p = targetHome.add(Math.cos(angle) * radius, 0.15D + t * 0.05D, Math.sin(angle) * radius);
                        puff(i % 2 == 0 ? particle : dust, p, 1, 0.03D);
                    }
                }
                break;
            }
            default: {
                if (t % 2 == 0) {
                    double angle = t * 0.6D;
                    Vec3 p = userHome.add(Math.cos(angle) * 0.6D, t * 0.06D, Math.sin(angle) * 0.6D);
                    puff(dust, p, 3, 0.05D);
                    puff(ParticleTypes.HAPPY_VILLAGER, p, 2, 0.1D);
                }
            }
        }
    }
}
