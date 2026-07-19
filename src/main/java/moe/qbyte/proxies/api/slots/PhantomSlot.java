package moe.qbyte.proxies.api.slots;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.IndexModifier;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;

public class PhantomSlot extends ResourceHandlerSlot implements ICustomSlot {
    public PhantomSlot(ResourceHandler<ItemResource> handler, IndexModifier<ItemResource> modifier, int index, int xPosition, int yPosition) {
        super(handler, modifier, index, xPosition, yPosition);
    }

    @Override
    public ItemStack click(AbstractContainerMenu menu, int button, ClickType mode, Player player) {
        ItemStack held = menu.getCarried().copy();
        if(!held.isEmpty())
            held.setCount(1);

        switch (mode) {
            case THROW:
                this.set(ItemStack.EMPTY);
                break;
            case SWAP:
                break;
            case PICKUP:
            case PICKUP_ALL:
                if (button == 0 || button == 1) {
                    if (!held.isEmpty()) {
                        this.set(held);
                    } else {
                        this.set(ItemStack.EMPTY);
                    }
                } else {
                    this.set(ItemStack.EMPTY);
                }
                break;
            case QUICK_MOVE:
            case QUICK_CRAFT:
                this.set(held);
                break;
            default:
                break;
        }
        menu.broadcastChanges();
        return ItemStack.EMPTY;
    }

    @Override
    public boolean mayPickup(Player playerIn) {
        return false;
    }

    // remove(int) is final on StackCopySlot now; mayPickup=false already
    // keeps vanilla from pulling anything out of the slot
}
