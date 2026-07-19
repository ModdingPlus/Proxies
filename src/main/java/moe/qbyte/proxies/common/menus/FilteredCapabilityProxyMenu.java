package moe.qbyte.proxies.common.menus;

import moe.qbyte.proxies.api.filtering.FilterSettings;
import moe.qbyte.proxies.api.slots.PhantomSlot;
import moe.qbyte.proxies.common.blockentities.filters.FilteredCapabilityProxyBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class FilteredCapabilityProxyMenu extends BaseMenu {
    private FilteredCapabilityProxyBlockEntity<?> proxy;

    private final FilterSettings filterSettings = new FilterSettings();

    public FilteredCapabilityProxyMenu(int windowId, Level level, BlockPos pos, Inventory playerInventory, Player player) {
        super(ModMenus.FILTERED_CAPABILITY_PROXY.get(), windowId, playerInventory, level.getBlockEntity(pos));

        if(blockEntity instanceof FilteredCapabilityProxyBlockEntity) {
            this.proxy = (FilteredCapabilityProxyBlockEntity<?>) blockEntity;
            this.addSlotRange(proxy.getFilterItemHandler(), proxy.getFilterItemHandler()::set, 0, 62, 18, 3, 18, PhantomSlot::new);
        }
        this.layoutPlayerInventorySlots(8, 50);

        addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return proxy.getFilter().getFilterSettings().toNumber();
            }

            @Override
            public void set(int value) {
                filterSettings.fromNumber((byte) value);
            }
        });
    }

    /**
     * Filter settings ride the vanilla "enchant button" packet, same as the 1.16
     * version did (the id is the packed {@link FilterSettings} byte); the client
     * counterpart is MultiPlayerGameMode#handleInventoryButtonClick.
     */
    @Override
    public boolean clickMenuButton(Player player, int id) {
        FilterSettings incomingFilterSettings = FilterSettings.createFromNumber((byte) id);

        if(!this.proxy.getFilter().getFilterSettings().equals(incomingFilterSettings)) {
            this.proxy.getFilter().getFilterSettings().copy(incomingFilterSettings);
            this.proxy.setChanged();
        }

        return true;
    }

    public FilterSettings getFilterSettings(){
        return this.filterSettings;
    }
    public FilteredCapabilityProxyBlockEntity<?> getBlockEntity(){
        return this.proxy;
    }

    //FIXME: shift-click moving is not implemented (carried over from the 1.16 version)
    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }
}
