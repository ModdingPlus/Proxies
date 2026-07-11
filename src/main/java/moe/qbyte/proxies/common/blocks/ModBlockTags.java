package moe.qbyte.proxies.common.blocks;

import moe.qbyte.proxies.Proxies;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlockTags {
    public static final TagKey<Block> ITEM_PROXIES = tag("item_proxies");
    public static final TagKey<Block> FLUID_PROXIES = tag("fluid_proxies");
    public static final TagKey<Block> ENERGY_PROXIES = tag("energy_proxies");

    public static final TagKey<Block> PROXIES = tag("proxies");
    public static final TagKey<Block> REGULAR_PROXIES = tag("regular_proxies");
    public static final TagKey<Block> SIDED_PROXIES = tag("sided_proxies");
    public static final TagKey<Block> NULLSIDED_PROXIES = tag("nullsided_proxies");
    public static final TagKey<Block> JUNCTION_PROXIES = tag("junction_proxies");
    public static final TagKey<Block> FILTERED_PROXIES = tag("filtered_proxies");
    public static final TagKey<Block> MERGER_PROXIES = tag("merger_proxies");

    private static TagKey<Block> tag(String name) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(Proxies.MODID, name));
    }
}
