package moe.qbyte.proxies.common.blockentities.filters;

import moe.qbyte.proxies.api.SideMapping;
import moe.qbyte.proxies.api.filtering.IConfigurableFilter;
import moe.qbyte.proxies.common.blockentities.GenericCapabilityProxyBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;

import java.util.function.Function;

public class FilteredCapabilityProxyBlockEntity<T,U> extends GenericCapabilityProxyBlockEntity {
    private final ItemStackHandler filterItemHandler = new ItemStackHandler(3){ protected void onContentsChanged(int slot){setChanged();} };
    private final IConfigurableFilter<U> filter;

    public FilteredCapabilityProxyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Function<IItemHandler, IConfigurableFilter<U>> filterFactory) {
        super(type, pos, state, SideMapping.REGULAR);
        this.filter = filterFactory.apply(this.filterItemHandler);
    }

    public IItemHandler getFilterItemHandler() {
        return this.filterItemHandler;
    }

    public IConfigurableFilter<U> getFilter() {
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

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);
        // carry the filter over to the dropped item (the loot table copies block
        // entity components; placement restores BLOCK_ENTITY_DATA automatically);
        // replaces the old BlockEntityTag loot NBT copy
        if (this.getLevel() != null) {
            CompoundTag tag = new CompoundTag();
            tag.put("filter", this.filterItemHandler.serializeNBT(this.getLevel().registryAccess()));
            tag.putByte("filter_settings", this.filter.getFilterSettings().toNumber());
            tag.putString("id", BlockEntityType.getKey(this.getType()).toString());
            components.set(DataComponents.BLOCK_ENTITY_DATA, CustomData.of(tag));
        }
    }
}
