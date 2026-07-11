package moe.qbyte.proxies.common.blockentities.filters;

import moe.qbyte.proxies.api.filtering.FilteredItemHandlerWrapper;
import moe.qbyte.proxies.api.filtering.ItemHandlerItemFilter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;

public class FilteredItemProxyBlockEntity extends FilteredCapabilityProxyBlockEntity<IItemHandler, ItemStack> {
    public FilteredItemProxyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state, ItemHandlerItemFilter::new);
        this.addWrapperFunction(Capabilities.ItemHandler.BLOCK, (handler)-> new FilteredItemHandlerWrapper(this.getFilter(), handler));
    }
}
