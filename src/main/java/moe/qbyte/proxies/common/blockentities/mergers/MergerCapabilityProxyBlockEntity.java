package moe.qbyte.proxies.common.blockentities.mergers;

import moe.qbyte.proxies.api.CapabilityPointer;
import moe.qbyte.proxies.api.CapabilityProxy;
import moe.qbyte.proxies.api.mergers.IMergerFunction;
import moe.qbyte.proxies.api.mergers.MergerFunctionMap;
import moe.qbyte.proxies.common.blockentities.CommonCapabilityProxyBlockEntity;
import moe.qbyte.proxies.common.blocks.CapabilityProxyBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.BlockCapability;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@ParametersAreNonnullByDefault
public class MergerCapabilityProxyBlockEntity extends CommonCapabilityProxyBlockEntity {
    private final MergerFunctionMap mergerFunctions = new MergerFunctionMap();
    // resolved (possibly merged) handlers per capability; cleared on invalidation
    protected final HashMap<BlockCapability<?, ?>, Optional<?>> handlers = new HashMap<>();

    private boolean resolving = false;

    public MergerCapabilityProxyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public <T> MergerCapabilityProxyBlockEntity addMergerFunction(BlockCapability<T, Direction> capability, IMergerFunction<T> mergerFunction){
        this.mergerFunctions.putMergerFunction(capability, mergerFunction);
        return this;
    }

    @Override
    public boolean canResolve(BlockCapability<?, Direction> capability, @Nullable Direction accessedSide, @Nullable Direction actualSide, int chainIndex) {
        return true;
    }

    @Override
    @Nullable
    public <T> T resolve(BlockCapability<T, Direction> capability, @Nullable Direction accessedSide, @Nullable Direction actualSide, int chainIndex) {
        Direction facing = this.getBlockState().getValue(CapabilityProxyBlock.FACING);

        if(!this.handlers.containsKey(capability)){

            if(this.mergerFunctions.containsKey(capability)) {
                int remainingLength = this.getMaxProxyChainLength(capability, accessedSide, actualSide) - chainIndex;

                List<T> targetHandlers = new ArrayList<>();

                T front = this.resolveFor(this.getBlockPos().relative(facing), capability, facing.getOpposite(), remainingLength);
                T back = this.resolveFor(this.getBlockPos().relative(facing.getOpposite()), capability, facing, remainingLength);
                if (front != null) targetHandlers.add(front);
                if (back != null) targetHandlers.add(back);

                if (targetHandlers.size()>1){
                    this.handlers.put(capability, Optional.of(this.mergerFunctions.getMergerFunction(capability).merge(targetHandlers)));
                }else if(targetHandlers.size()==1){
                    this.handlers.put(capability, Optional.of(targetHandlers.get(0)));
                } else {
                    this.handlers.put(capability, Optional.empty());
                }

                // watch both input positions so any change there wakes our consumers
                this.listenToNodePosition(this.getBlockPos().relative(facing));
                this.listenToNodePosition(this.getBlockPos().relative(facing.getOpposite()));
            } else {
                this.handlers.put(capability, Optional.empty());
            }
        }
        //noinspection unchecked
        return (T) this.handlers.get(capability).orElse(null);
    }

    @Nullable
    public <T> T resolveFor(BlockPos targetPos, BlockCapability<T, Direction> capability, @Nullable Direction side, int maxChainLength){
        try {
            //check for infinite loop
            if (!this.isResolving()) {
                this.setResolving();

                Level level = this.getLevel();
                if (level == null || !level.isLoaded(targetPos))
                    return null;

                BlockEntity blockEntity = level.getBlockEntity(targetPos);

                if (blockEntity instanceof CapabilityProxy capabilityProxy) {
                    T ret;
                    if(capabilityProxy.canResolve(capability, side, side, maxChainLength)){
                        ret = capabilityProxy.resolve(capability, side, side, maxChainLength);
                    } else {
                        ret = capabilityProxy.getProxyCapabilityHandler(capability, side, side, maxChainLength);
                    }
                    capabilityProxy.addInvalidationListener(capability, this::invalidateCachedHandlers);
                    return ret;
                } else {
                    // plain target (or none): query the level directly
                    return level.getCapability(capability, targetPos, side);
                }
            } else {
                return null;
            }
        } catch (StackOverflowError stackOverflowError){
            //making really sure that it doesn't happen
            return null;
        } finally {
            this.setResolved();
        }
    }

    private void setResolving() { this.resolving = true; }
    private boolean isResolving() { return this.resolving; }
    private void setResolved() { this.resolving = false; }

    @Override
    public void invalidateCachedHandlers() {
        this.handlers.clear();
        super.invalidateCachedHandlers();
    }

    @Override
    public <T> CapabilityPointer<T> getProxyCapabilityPointer(BlockCapability<T, Direction> capability, @Nullable Direction accessedSide, @Nullable Direction actualSide, int chainIndex) {
        return CapabilityPointer.empty();
    }
}
