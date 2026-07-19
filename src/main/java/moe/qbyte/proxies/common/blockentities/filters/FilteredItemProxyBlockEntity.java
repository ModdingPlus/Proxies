package moe.qbyte.proxies.common.blockentities.filters;

import moe.qbyte.proxies.api.filtering.FilteredResourceHandlerWrapper;
import moe.qbyte.proxies.api.filtering.ItemHandlerItemFilter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.item.ItemResource;

public class FilteredItemProxyBlockEntity extends FilteredCapabilityProxyBlockEntity<ItemResource> {
    public FilteredItemProxyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state, ItemHandlerItemFilter::new);
        this.addWrapperFunction(Capabilities.Item.BLOCK, (handler)-> new FilteredResourceHandlerWrapper<>(this.getFilter(), handler));
    }
}
