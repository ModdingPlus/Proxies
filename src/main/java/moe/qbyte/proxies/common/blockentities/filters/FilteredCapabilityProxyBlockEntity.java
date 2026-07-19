package moe.qbyte.proxies.common.blockentities.filters;

import moe.qbyte.proxies.api.SideMapping;
import moe.qbyte.proxies.api.filtering.IConfigurableFilter;
import moe.qbyte.proxies.common.blockentities.GenericCapabilityProxyBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.resource.Resource;

import java.util.function.Function;

public class FilteredCapabilityProxyBlockEntity<T extends Resource> extends GenericCapabilityProxyBlockEntity {
    private final ItemStacksResourceHandler filterItemHandler = new ItemStacksResourceHandler(3){
        @Override
        protected void onContentsChanged(int index, ItemStack previousContents){ setChanged(); }
    };
    private final IConfigurableFilter<T> filter;

    public FilteredCapabilityProxyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Function<ResourceHandler<ItemResource>, IConfigurableFilter<T>> filterFactory) {
        super(type, pos, state, SideMapping.REGULAR);
        this.filter = filterFactory.apply(this.filterItemHandler);
    }

    public ItemStacksResourceHandler getFilterItemHandler() {
        return this.filterItemHandler;
    }

    public IConfigurableFilter<T> getFilter() {
        return this.filter;
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        this.filterItemHandler.deserializeNBT(registries, tag.getCompound("filter"));
        this.filter.getFilterSettings().fromNumber(tag.getByte("filter_settings"));
        super.loadAdditional(tag, registries);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        tag.put("filter", filterItemHandler.serializeNBT(registries));
        tag.putByte("filter_settings", filter.getFilterSettings().toNumber());
        super.saveAdditional(tag, registries);
    }
}
