package moe.qbyte.proxies.common.blocks;

import moe.qbyte.proxies.api.CapabilityProxyBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.BiFunction;

public class MergerCapabilityProxyBlock extends CapabilityProxyBlock {

    protected MergerCapabilityProxyBlock(Properties properties, BiFunction<BlockPos, BlockState, BlockEntity> blockEntityFactory) {
        super(properties, blockEntityFactory);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if(!level.isClientSide() && (state.getValue(FACING)==direction || state.getValue(FACING)==direction.getOpposite())){
            if(level.getBlockEntity(pos) instanceof CapabilityProxyBlockEntity proxy){
                proxy.invalidateCachedHandlers();
            }
        }
        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }
}
