package net.chaolux.lendersdelight.coomon.block;

import net.chaolux.lendersdelight.coomon.block.entity.PulsatingCraftingTableBlockEntity;
import net.chaolux.lendersdelight.registry.block.ModBlockEntityTypes;
import net.chaolux.lendersdelight.registry.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.network.NetworkHooks;

import javax.annotation.Nullable;

public class PulsatingCraftingTableBlock extends BaseEntityBlock {
    public PulsatingCraftingTableBlock(Properties properties) {
        super(properties);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return ModBlockEntityTypes.PULSATING_CRAFTING_TABLE_BLOCK_ENTITY.get().create(blockPos,blockState);
    }

    @Override
    public RenderShape getRenderShape(BlockState blockState) {
        return RenderShape.MODEL;
    }

    @Override
    public InteractionResult use(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        if(!level.isClientSide && player instanceof ServerPlayer serverPlayer && level.getBlockEntity(blockPos) instanceof PulsatingCraftingTableBlockEntity pulsatingCraftingTableBlockEntity) NetworkHooks.openScreen(serverPlayer,pulsatingCraftingTableBlockEntity,friendlyByteBuf -> friendlyByteBuf.writeBlockPos(blockPos));
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void onRemove(BlockState blockState,Level level,BlockPos blockPos,BlockState state,boolean value) {
        if(!blockState.is(state.getBlock()) && level.getBlockEntity(blockPos) instanceof PulsatingCraftingTableBlockEntity pulsatingCraftingTableBlockEntity) {
            if(!level.isClientSide) Containers.dropContents(level,blockPos,pulsatingCraftingTableBlockEntity);
            level.updateNeighbourForOutputSignal(blockPos,this);
        }
        super.onRemove(blockState,level,blockPos,state,value);
    }
}
