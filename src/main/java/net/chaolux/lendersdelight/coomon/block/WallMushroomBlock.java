package net.chaolux.lendersdelight.coomon.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;

public class WallMushroomBlock extends HorizontalDirectionalBlock {
    public WallMushroomBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext blockPlaceContext) {
        for(Direction direction : blockPlaceContext.getNearestLookingDirections()) {
            if(direction.getAxis().isHorizontal()) {
                BlockState blockState=defaultBlockState().setValue(FACING,direction.getOpposite());
                if(blockState.canSurvive(blockPlaceContext.getLevel(),blockPlaceContext.getClickedPos())) return blockState;
            }
        }
        return null;
    }

    @Override
    public BlockState rotate(BlockState blockState, Rotation rotation) {
        return blockState.setValue(FACING,rotation.rotate(blockState.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState blockState, Mirror mirror) {
        return blockState.rotate(mirror.getRotation(blockState.getValue(FACING)));
    }

    @Override
    public boolean canSurvive(BlockState blockState, LevelReader levelReader, BlockPos blockPos) {
        Direction direction=blockState.getValue(FACING);
        BlockPos pos=blockPos.relative(direction.getOpposite());
        return levelReader.getBlockState(pos).isFaceSturdy(levelReader,pos,direction);
    }

    @Override
    public BlockState updateShape(BlockState blockState, Direction direction, BlockState state, LevelAccessor levelAccessor,BlockPos blockPos,BlockPos pos) {
        return !blockState.canSurvive(levelAccessor,blockPos) ? Blocks.AIR.defaultBlockState() : blockState;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState> blockBlockStateBuilder) {
        blockBlockStateBuilder.add(FACING);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return switch (blockState.getValue(FACING)) {
            case NORTH -> Block.box(0,0,0,16,16,16);
            case SOUTH -> Block.box(0,0,0,16,16,16);
            case EAST -> Block.box(0,0,0,16,16,16);
            default -> Block.box(0,0,0,16,16,16);
        };
    }
}
