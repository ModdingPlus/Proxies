package moe.qbyte.proxies.common.items;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.common.blocks.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Proxies.MODID);

    public static final DeferredItem<Item> ITEM_PROXY = ITEMS.register("item_proxy", () -> new BlockItem(ModBlocks.ITEM_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> SIDED_ITEM_PROXY = ITEMS.register("sided_item_proxy", () -> new BlockItem(ModBlocks.SIDED_ITEM_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> NULLSIDED_ITEM_PROXY = ITEMS.register("nullsided_item_proxy", () -> new BlockItem(ModBlocks.NULLSIDED_ITEM_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> JUNCTION_ITEM_PROXY = ITEMS.register("junction_item_proxy", () -> new BlockItem(ModBlocks.JUNCTION_ITEM_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> SIDED_JUNCTION_ITEM_PROXY = ITEMS.register("sided_junction_item_proxy", () -> new BlockItem(ModBlocks.SIDED_JUNCTION_ITEM_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> FILTERED_ITEM_PROXY = ITEMS.register("filtered_item_proxy", () -> new BlockItem(ModBlocks.FILTERED_ITEM_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> MERGER_ITEM_PROXY = ITEMS.register("merger_item_proxy", () -> new BlockItem(ModBlocks.MERGER_ITEM_PROXY.get(), new Item.Properties()));

    public static final DeferredItem<Item> FLUID_PROXY = ITEMS.register("fluid_proxy", () -> new BlockItem(ModBlocks.FLUID_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> SIDED_FLUID_PROXY = ITEMS.register("sided_fluid_proxy", () -> new BlockItem(ModBlocks.SIDED_FLUID_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> NULLSIDED_FLUID_PROXY = ITEMS.register("nullsided_fluid_proxy", () -> new BlockItem(ModBlocks.NULLSIDED_FLUID_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> JUNCTION_FLUID_PROXY = ITEMS.register("junction_fluid_proxy", () -> new BlockItem(ModBlocks.JUNCTION_FLUID_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> SIDED_JUNCTION_FLUID_PROXY = ITEMS.register("sided_junction_fluid_proxy", () -> new BlockItem(ModBlocks.SIDED_JUNCTION_FLUID_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> FILTERED_FLUID_PROXY = ITEMS.register("filtered_fluid_proxy", () -> new BlockItem(ModBlocks.FILTERED_FLUID_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> MERGER_FLUID_PROXY = ITEMS.register("merger_fluid_proxy", () -> new BlockItem(ModBlocks.MERGER_FLUID_PROXY.get(), new Item.Properties()));

    public static final DeferredItem<Item> ENERGY_PROXY = ITEMS.register("energy_proxy", () -> new BlockItem(ModBlocks.ENERGY_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> JUNCTION_ENERGY_PROXY = ITEMS.register("junction_energy_proxy", () -> new BlockItem(ModBlocks.JUNCTION_ENERGY_PROXY.get(), new Item.Properties()));
    public static final DeferredItem<Item> MERGER_ENERGY_PROXY = ITEMS.register("merger_energy_proxy", () -> new BlockItem(ModBlocks.MERGER_ENERGY_PROXY.get(), new Item.Properties()));
}
