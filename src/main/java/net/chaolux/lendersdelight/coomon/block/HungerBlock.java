package net.chaolux.lendersdelight.coomon.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public class HungerBlock extends Block {
    public HungerBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void stepOn(Level level, BlockPos blockPos, BlockState blockState, Entity entity) {
        super.stepOn(level,blockPos,blockState,entity);
        if(!level.isClientSide && entity instanceof Player player) {
            if(!level.getBlockTicks().hasScheduledTick(blockPos,this)) {
                AABB aabb=new AABB(blockPos).inflate(1);
                for (Player players : level.getEntitiesOfClass(Player.class,aabb)) {
                    players.addEffect(new MobEffectInstance(MobEffects.HUNGER,60,1,true,true));

                }
                level.scheduleTick(blockPos,this,6000);
            }
        }
    }
}
