package moe.qbyte.proxies.common.blockentities.filters;

import moe.qbyte.proxies.api.filtering.FilteredFluidHandlerWrapper;
import moe.qbyte.proxies.api.filtering.ItemHandlerFluidFilter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

public class FilteredFluidProxyBlockEntity extends FilteredCapabilityProxyBlockEntity<IFluidHandler, FluidStack> {
    public FilteredFluidProxyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state, ItemHandlerFluidFilter::new);
        this.addWrapperFunction(Capabilities.FluidHandler.BLOCK, (handler)-> new FilteredFluidHandlerWrapper(this.getFilter(), handler));
    }
}
