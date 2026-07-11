package moe.qbyte.proxies.api.slots;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;

public interface ICustomSlot {
    ItemStack click(AbstractContainerMenu menu, int button, ClickType mode, Player player);
}
