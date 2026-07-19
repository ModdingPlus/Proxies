package moe.qbyte.proxies.common.items;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.common.blocks.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Proxies.MODID);

    public static final DeferredItem<BlockItem> ITEM_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.ITEM_PROXY);
    public static final DeferredItem<BlockItem> SIDED_ITEM_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.SIDED_ITEM_PROXY);
    public static final DeferredItem<BlockItem> NULLSIDED_ITEM_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.NULLSIDED_ITEM_PROXY);
    public static final DeferredItem<BlockItem> JUNCTION_ITEM_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.JUNCTION_ITEM_PROXY);
    public static final DeferredItem<BlockItem> SIDED_JUNCTION_ITEM_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.SIDED_JUNCTION_ITEM_PROXY);
    public static final DeferredItem<BlockItem> FILTERED_ITEM_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.FILTERED_ITEM_PROXY);
    public static final DeferredItem<BlockItem> MERGER_ITEM_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.MERGER_ITEM_PROXY);

    public static final DeferredItem<BlockItem> FLUID_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.FLUID_PROXY);
    public static final DeferredItem<BlockItem> SIDED_FLUID_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.SIDED_FLUID_PROXY);
    public static final DeferredItem<BlockItem> NULLSIDED_FLUID_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.NULLSIDED_FLUID_PROXY);
    public static final DeferredItem<BlockItem> JUNCTION_FLUID_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.JUNCTION_FLUID_PROXY);
    public static final DeferredItem<BlockItem> SIDED_JUNCTION_FLUID_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.SIDED_JUNCTION_FLUID_PROXY);
    public static final DeferredItem<BlockItem> FILTERED_FLUID_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.FILTERED_FLUID_PROXY);
    public static final DeferredItem<BlockItem> MERGER_FLUID_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.MERGER_FLUID_PROXY);

    public static final DeferredItem<BlockItem> ENERGY_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.ENERGY_PROXY);
    public static final DeferredItem<BlockItem> JUNCTION_ENERGY_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.JUNCTION_ENERGY_PROXY);
    public static final DeferredItem<BlockItem> MERGER_ENERGY_PROXY = ITEMS.registerSimpleBlockItem(ModBlocks.MERGER_ENERGY_PROXY);
}
