package moe.qbyte.proxies.common.blocks;

import moe.qbyte.proxies.api.CapabilityProxyBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;

import java.util.function.BiFunction;

public class CapabilityProxyBlock extends CommonProxyBlock {
    public static final DirectionProperty FACING = DirectionalBlock.FACING;

    protected CapabilityProxyBlock(Properties properties, BiFunction<BlockPos, BlockState, BlockEntity> blockEntityFactory) {
        super(properties, blockEntityFactory);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder.add(FACING));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getClickedFace().getOpposite());
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if(!level.isClientSide() && state.getValue(FACING)==direction){
            if(level.getBlockEntity(pos) instanceof CapabilityProxyBlockEntity proxy){
                proxy.invalidateCachedHandlers();
            }
        }
        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }
}
