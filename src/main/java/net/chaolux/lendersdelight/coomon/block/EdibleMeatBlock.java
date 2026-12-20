package net.chaolux.lendersdelight.coomon.block;

import net.chaolux.lendersdelight.registry.effect.ModEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;

public class EdibleMeatBlock extends Block {
    public static IntegerProperty LAYERS;
    public static VoxelShape[] SHAPES;
    public EdibleMeatBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(LAYERS,1));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> blockBlockStateBuilder) {
        blockBlockStateBuilder.add(LAYERS);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext blockPlaceContext) {
        BlockState blockState=blockPlaceContext.getLevel().getBlockState(blockPlaceContext.getClickedPos());
        return blockState.is(this) ? blockState.setValue(LAYERS,Math.min(8,blockState.getValue(LAYERS) + 1)) : defaultBlockState();
    }

    @Override
    public boolean canBeReplaced(BlockState blockState,BlockPlaceContext blockPlaceContext) {
        return blockPlaceContext.getItemInHand().getItem() instanceof BlockItem blockItem && blockItem.getBlock() == this && blockState.getValue(LAYERS) < 8;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return SHAPES[blockState.getValue(LAYERS) - 1];
    }

    @Override
    public InteractionResult use(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        if(player.getItemInHand(interactionHand).getItem() instanceof BlockItem blockItem && blockItem.getBlock() == this) return InteractionResult.PASS;
        if(player.hasEffect(ModEffects.FUNGAL_MADNESS.get())) return InteractionResult.FAIL;
        if(!player.canEat(false)) return InteractionResult.PASS;
        if(!level.isClientSide) {
            player.getFoodData().eat(1,0.0f);
            if(blockState.getValue(LAYERS) == 1) {
                level.removeBlock(blockPos,false);
            } else {
                level.setBlock(blockPos,blockState.setValue(LAYERS,blockState.getValue(LAYERS) - 1),3);
            }
            level.levelEvent(2001,blockPos,Block.getId(blockState));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    static {
        LAYERS= BlockStateProperties.LAYERS;
        SHAPES=new VoxelShape[8];
        for(int index=0;index < SHAPES.length;index++) {
            SHAPES[index]=Block.box(0,0,0,16,(index + 1) * 2,16);
        }
    }
}
