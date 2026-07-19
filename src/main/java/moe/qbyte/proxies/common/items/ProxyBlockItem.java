package moe.qbyte.proxies.common.items;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;

import java.util.function.Consumer;

/**
 * Block.appendHoverText is gone; the per-block "tooltip.proxies.*" line now
 * rides the item side instead.
 */
public class ProxyBlockItem extends BlockItem {
    public ProxyBlockItem(Block block, Item.Properties properties) {
        super(block, properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag) {
        tooltipAdder.accept(Component.translatable(Util.makeDescriptionId("tooltip", BuiltInRegistries.BLOCK.getKey(this.getBlock()))));
        super.appendHoverText(stack, context, tooltipDisplay, tooltipAdder, flag);
    }
}
