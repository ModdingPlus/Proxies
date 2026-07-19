package moe.qbyte.proxies.common.items;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.common.blocks.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Proxies.MODID);

    // same shape as registerSimpleBlockItem, but with the tooltip-adding ProxyBlockItem
    private static DeferredItem<BlockItem> register(DeferredBlock<Block> block) {
        return ITEMS.registerItem(block.getId().getPath(),
                props -> new ProxyBlockItem(block.get(), props),
                () -> new Item.Properties().useBlockDescriptionPrefix());
    }

    public static final DeferredItem<BlockItem> ITEM_PROXY = register(ModBlocks.ITEM_PROXY);
    public static final DeferredItem<BlockItem> SIDED_ITEM_PROXY = register(ModBlocks.SIDED_ITEM_PROXY);
    public static final DeferredItem<BlockItem> NULLSIDED_ITEM_PROXY = register(ModBlocks.NULLSIDED_ITEM_PROXY);
    public static final DeferredItem<BlockItem> JUNCTION_ITEM_PROXY = register(ModBlocks.JUNCTION_ITEM_PROXY);
    public static final DeferredItem<BlockItem> SIDED_JUNCTION_ITEM_PROXY = register(ModBlocks.SIDED_JUNCTION_ITEM_PROXY);
    public static final DeferredItem<BlockItem> FILTERED_ITEM_PROXY = register(ModBlocks.FILTERED_ITEM_PROXY);
    public static final DeferredItem<BlockItem> MERGER_ITEM_PROXY = register(ModBlocks.MERGER_ITEM_PROXY);

    public static final DeferredItem<BlockItem> FLUID_PROXY = register(ModBlocks.FLUID_PROXY);
    public static final DeferredItem<BlockItem> SIDED_FLUID_PROXY = register(ModBlocks.SIDED_FLUID_PROXY);
    public static final DeferredItem<BlockItem> NULLSIDED_FLUID_PROXY = register(ModBlocks.NULLSIDED_FLUID_PROXY);
    public static final DeferredItem<BlockItem> JUNCTION_FLUID_PROXY = register(ModBlocks.JUNCTION_FLUID_PROXY);
    public static final DeferredItem<BlockItem> SIDED_JUNCTION_FLUID_PROXY = register(ModBlocks.SIDED_JUNCTION_FLUID_PROXY);
    public static final DeferredItem<BlockItem> FILTERED_FLUID_PROXY = register(ModBlocks.FILTERED_FLUID_PROXY);
    public static final DeferredItem<BlockItem> MERGER_FLUID_PROXY = register(ModBlocks.MERGER_FLUID_PROXY);

    public static final DeferredItem<BlockItem> ENERGY_PROXY = register(ModBlocks.ENERGY_PROXY);
    public static final DeferredItem<BlockItem> JUNCTION_ENERGY_PROXY = register(ModBlocks.JUNCTION_ENERGY_PROXY);
    public static final DeferredItem<BlockItem> MERGER_ENERGY_PROXY = register(ModBlocks.MERGER_ENERGY_PROXY);
}
