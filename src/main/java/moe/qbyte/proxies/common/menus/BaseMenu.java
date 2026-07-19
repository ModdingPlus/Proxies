package moe.qbyte.proxies.common.menus;

import moe.qbyte.proxies.api.slots.ICustomSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.transfer.IndexModifier;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;

import org.jspecify.annotations.Nullable;

public abstract class BaseMenu extends AbstractContainerMenu {

    protected Inventory playerInventory;
    protected BlockEntity blockEntity;

    protected BaseMenu(@Nullable MenuType<?> type, int id, Inventory playerInventory, BlockEntity blockEntity) {
        super(type, id);
        this.blockEntity = blockEntity;
        this.playerInventory = playerInventory;
    }

    @Override
    public void clicked(int index, int button, ClickType mode, Player player) {
        if(index>=0){
            Slot s=getSlot(index);
            if(s instanceof ICustomSlot customSlot){
                customSlot.click(this, button, mode, player);
                return;
            }
        }
        super.clicked(index, button, mode, player);
    }

    @Override
    public boolean stillValid(Player player) {
        //noinspection ConstantConditions
        return AbstractContainerMenu.stillValid(ContainerLevelAccess.create(blockEntity.getLevel(), blockEntity.getBlockPos()), player, blockEntity.getBlockState().getBlock());
    }

    protected int addSlotRange(ResourceHandler<ItemResource> handler, IndexModifier<ItemResource> modifier, int index, int x, int y, int amount, int dx, ResourceSlotFactory factory) {
        for (int i = 0 ; i < amount ; i++) {
            addSlot(factory.create(handler, modifier, index, x, y));
            x += dx;
            index++;
        }
        return index;
    }

    // player slots use plain vanilla slots now instead of the old
    // InvWrapper + SlotItemHandler pair (both gone with the transfer API)
    protected void layoutPlayerInventorySlots(int leftCol, int topRow) {
        // Player inventory
        for (int row = 0 ; row < 3 ; row++) {
            for (int col = 0 ; col < 9 ; col++) {
                this.addSlot(new Slot(this.playerInventory, 9 + row * 9 + col, leftCol + col * 18, topRow + row * 18));
            }
        }

        // Hotbar
        topRow += 58;
        for (int col = 0 ; col < 9 ; col++) {
            this.addSlot(new Slot(this.playerInventory, col, leftCol + col * 18, topRow));
        }
    }

    @FunctionalInterface
    public interface ResourceSlotFactory {
        ResourceHandlerSlot create(ResourceHandler<ItemResource> handler, IndexModifier<ItemResource> modifier, int index, int x, int y);
    }
}
