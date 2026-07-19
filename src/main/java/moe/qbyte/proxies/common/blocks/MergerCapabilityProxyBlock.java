package moe.qbyte.proxies.common.blocks;

import moe.qbyte.proxies.api.CapabilityProxyBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.BiFunction;

public class MergerCapabilityProxyBlock extends CapabilityProxyBlock {

    protected MergerCapabilityProxyBlock(Properties properties, BiFunction<BlockPos, BlockState, BlockEntity> blockEntityFactory) {
        super(properties, blockEntityFactory);
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess scheduledTickAccess, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
        if(!level.isClientSide() && (state.getValue(FACING)==direction || state.getValue(FACING)==direction.getOpposite())){
            if(level.getBlockEntity(pos) instanceof CapabilityProxyBlockEntity proxy){
                proxy.invalidateCachedHandlers();
            }
        }
        return super.updateShape(state, level, scheduledTickAccess, pos, direction, neighborPos, neighborState, random);
    }
}
