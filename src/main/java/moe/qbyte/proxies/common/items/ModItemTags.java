package moe.qbyte.proxies.common.items;

import moe.qbyte.proxies.Proxies;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {
    public static final TagKey<Item> ITEM_PROXIES = tag("item_proxies");
    public static final TagKey<Item> FLUID_PROXIES = tag("fluid_proxies");
    public static final TagKey<Item> ENERGY_PROXIES = tag("energy_proxies");

    public static final TagKey<Item> PROXIES = tag("proxies");
    public static final TagKey<Item> REGULAR_PROXIES = tag("regular_proxies");
    public static final TagKey<Item> SIDED_PROXIES = tag("sided_proxies");
    public static final TagKey<Item> NULLSIDED_PROXIES = tag("nullsided_proxies");
    public static final TagKey<Item> JUNCTION_PROXIES = tag("junction_proxies");
    public static final TagKey<Item> FILTERED_PROXIES = tag("filtered_proxies");
    public static final TagKey<Item> MERGER_PROXIES = tag("merger_proxies");

    private static TagKey<Item> tag(String name) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(Proxies.MODID, name));
    }
}
