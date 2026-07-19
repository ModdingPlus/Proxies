package moe.qbyte.proxies.common.blockentities.filters;

import moe.qbyte.proxies.api.filtering.FilteredResourceHandlerWrapper;
import moe.qbyte.proxies.api.filtering.ItemHandlerFluidFilter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.fluid.FluidResource;

public class FilteredFluidProxyBlockEntity extends FilteredCapabilityProxyBlockEntity<FluidResource> {
    public FilteredFluidProxyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state, ItemHandlerFluidFilter::new);
        this.addWrapperFunction(Capabilities.Fluid.BLOCK, (handler)-> new FilteredResourceHandlerWrapper<>(this.getFilter(), handler));
    }
}
