package moe.qbyte.proxies.common.menus;

import moe.qbyte.proxies.api.slots.ICustomSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.SlotItemHandler;
import net.neoforged.neoforge.items.wrapper.InvWrapper;
import net.minecraft.world.level.block.entity.BlockEntity;

import javax.annotation.Nullable;

public abstract class BaseMenu extends AbstractContainerMenu {

    protected Inventory playerInventory;
    protected InvWrapper playerInventoryHandler;
    protected BlockEntity blockEntity;

    protected BaseMenu(@Nullable MenuType<?> type, int id, Inventory playerInventory, BlockEntity blockEntity) {
        super(type, id);
        this.blockEntity = blockEntity;
        this.playerInventoryHandler = new InvWrapper(playerInventory);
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


    protected int addSlotRange(IItemHandler handler, int index, int x, int y, int amount, int dx) {
        return this.addSlotRange(handler, index, x, y, amount, dx, SlotItemHandler::new);
    }
    protected int addSlotRange(IItemHandler handler, int index, int x, int y, int amount, int dx, QuadFunction<IItemHandler, Integer, Integer, Integer, ? extends SlotItemHandler> factory) {
        for (int i = 0 ; i < amount ; i++) {
            addSlot(factory.apply(handler, index, x, y));
            x += dx;
            index++;
        }
        return index;
    }

    protected int addSlotBox(IItemHandler handler, int index, int x, int y, int horAmount, int dx, int verAmount, int dy) {
        for (int j = 0 ; j < verAmount ; j++) {
            index = addSlotRange(handler, index, x, y, horAmount, dx);
            y += dy;
        }
        return index;
    }

    protected void layoutPlayerInventorySlots(IItemHandler inventory, int leftCol, int topRow) {
        // Player inventory
        addSlotBox(inventory, 9, leftCol, topRow, 9, 18, 3, 18);

        // Hotbar
        topRow += 58;
        this.addSlotRange(inventory, 0, leftCol, topRow, 9, 18);
    }

    @FunctionalInterface
    public interface QuadFunction<T,U,V,W,RET>{
        RET apply(T par1,U par2,V par3,W par4);
    }
}
