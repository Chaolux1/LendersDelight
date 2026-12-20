package net.chaolux.lendersdelight.coomon.block;

import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;

public class EternalLeavesBlock extends LeavesBlock {
    public EternalLeavesBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(PERSISTENT,true));
    }

    @Override
    public boolean isRandomlyTicking(BlockState blockState) {
        return false;
    }
}
