package net.chaolux.lendersdelight.coomon.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class GoldenBurgerEffect extends MobEffect {
    public GoldenBurgerEffect() {
        super(MobEffectCategory.BENEFICIAL,0xFFFFFF);
    }

    @Override
    public boolean isDurationEffectTick(int value,int data) {
        return true;
    }

    @Override
    public void applyEffectTick(LivingEntity livingEntity,int value) {
        if(livingEntity.level().isClientSide || !(livingEntity instanceof Player player)) return;
        if(player.tickCount % 20 == 0) {
            player.getFoodData().setFoodLevel(20);
            player.getFoodData().setSaturation(Math.min(1.0f,player.getFoodData().getSaturationLevel() + 0.1f));
        }
        if(player.tickCount % 100 == 0 && player.getHealth() < player.getMaxHealth()) player.heal(1.0f);
    }
}
