package net.chaolux.lendersdelight.coomon.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class FlowerPoisonEffect extends MobEffect {
    public FlowerPoisonEffect() {
        super(MobEffectCategory.HARMFUL,0xFFFFFF);
    }

    @Override
    public boolean isDurationEffectTick(int value,int data) {
        return value % Math.max(8,25 - data * 3) == 0;
    }

    @Override
    public void applyEffectTick(LivingEntity livingEntity, int value) {
        if(!livingEntity.level().isClientSide) livingEntity.hurt(livingEntity.damageSources().magic(),1.0f + value * 0.5f);
    }
}
