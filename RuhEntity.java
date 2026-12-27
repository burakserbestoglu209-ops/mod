package com.ruhdas;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;
import org.joml.Vector3f;

/** One entity class for every species; the entity type decides which species it is. */
public class RuhEntity extends TamableAnimal {
    private static final EntityDataAccessor<Integer> LEVEL =
            SynchedEntityData.defineId(RuhEntity.class, EntityDataSerializers.INT);

    private boolean companion;
    private boolean battling;

    public RuhEntity(EntityType<? extends RuhEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder attributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 40.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.FOLLOW_RANGE, 20.0D);
    }

    public static boolean canSpawn(EntityType<RuhEntity> type, ServerLevelAccessor level, MobSpawnType reason,
                                   BlockPos pos, RandomSource random) {
        return Mob.checkMobSpawnRules(type, level, reason, pos, random) && level.getRawBrightness(pos, 0) > 8;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(LEVEL, 0);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new FollowOwnerGoal(this, 1.15D, 5.0F, 2.0F, false));
        goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.7D));
        goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(4, new RandomLookAroundGoal(this));
    }

    public Species species() {
        return Species.byId(ForgeRegistries.ENTITY_TYPES.getKey(getType()).getPath());
    }

    public int ruhLevel() {
        return entityData.get(LEVEL);
    }

    /** Sets level and health; a negative health means "full". */
    public void setup(int level, float health) {
        entityData.set(LEVEL, level);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(species().maxHp(level));
        setHealth(health < 0.0F ? getMaxHealth() : Math.min(health, getMaxHealth()));
        setCustomName(Component.literal(species().title + " Sv." + level));
        setCustomNameVisible(true);
    }

    public void makeCompanion(Player owner) {
        companion = true;
        tame(owner);
    }

    public boolean isCompanion() {
        return companion;
    }

    public boolean isBattling() {
        return battling;
    }

    public void setBattling(boolean value) {
        battling = value;
        setNoAi(value);
        getNavigation().stop();
        setDeltaMovement(Vec3.ZERO);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) {
            if (random.nextInt(10) == 0) {
                int c = species().primary.color;
                level().addParticle(new DustParticleOptions(
                                new Vector3f((c >> 16 & 255) / 255.0F, (c >> 8 & 255) / 255.0F, (c & 255) / 255.0F), 0.6F),
                        getRandomX(0.6D), getRandomY(), getRandomZ(0.6D), 0.0D, 0.02D, 0.0D);
            }
            return;
        }
        if (ruhLevel() == 0) {
            setup(2 + random.nextInt(11), -1.0F);
        }
        if (!companion && !battling && tickCount % 100 == 0 && getHealth() > 0.0F) {
            heal(3.0F);
        }
    }

    /** Companions live in the player's party data, not in the world save. */
    @Override
    public boolean shouldBeSaved() {
        return !companion && super.shouldBeSaved();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("RuhLevel", ruhLevel());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        entityData.set(LEVEL, tag.getInt("RuhLevel"));
        setNoAi(false);
        setInvisible(false);
    }

    /** Players cannot hurt spirits: hitting a wild one starts a battle instead. */
    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return super.hurt(source, amount);
        }
        if (source.getEntity() instanceof ServerPlayer player && source.getDirectEntity() == player) {
            Battle.tryStart(player, this);
        }
        return false;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND) {
            return InteractionResult.PASS;
        }
        if (!companion && player instanceof ServerPlayer serverPlayer) {
            Battle.tryStart(serverPlayer, this);
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
        return null;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        switch (species()) {
            case KOZKUYRUK: return SoundEvents.FOX_AMBIENT;
            case AYAZDIS: return SoundEvents.WOLF_AMBIENT;
            case GOLGEPATI: return SoundEvents.CAT_AMBIENT;
            case BULUTKANAT: return SoundEvents.PARROT_AMBIENT;
            case SIMSEKKULAK: return SoundEvents.RABBIT_AMBIENT;
            default: return null;
        }
    }
}
