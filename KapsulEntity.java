package com.ruhdas;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

/** Visual only: the battle and party code decide what happens. */
public class KapsulEntity extends ThrowableItemProjectile {
    public KapsulEntity(EntityType<? extends KapsulEntity> type, Level level) {
        super(type, level);
    }

    public KapsulEntity(Level level, LivingEntity thrower) {
        super(RuhdasMod.KAPSUL.get(), thrower, level);
    }

    @Override
    protected Item getDefaultItem() {
        return RuhdasMod.KAPSUL_ITEM.get();
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && tickCount > 14) {
            discard();
        }
    }

    @Override
    protected void onHit(HitResult hit) {
        if (!level().isClientSide && tickCount > 2) {
            discard();
        }
    }
}
