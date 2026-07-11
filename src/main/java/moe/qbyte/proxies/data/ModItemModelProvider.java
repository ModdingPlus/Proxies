package moe.qbyte.proxies.data;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.common.blocks.ModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Proxies.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        this.withExistingParentBlock(ModBlocks.ITEM_PROXY.get());
        this.withExistingParentBlock(ModBlocks.SIDED_ITEM_PROXY.get());
        this.withExistingParentBlock(ModBlocks.NULLSIDED_ITEM_PROXY.get());
        this.withExistingParentBlock(ModBlocks.JUNCTION_ITEM_PROXY.get());
        this.withExistingParentBlock(ModBlocks.SIDED_JUNCTION_ITEM_PROXY.get());
        this.withExistingParentBlock(ModBlocks.FILTERED_ITEM_PROXY.get());
        this.withExistingParentBlock(ModBlocks.MERGER_ITEM_PROXY.get());

        this.withExistingParentBlock(ModBlocks.FLUID_PROXY.get());
        this.withExistingParentBlock(ModBlocks.SIDED_FLUID_PROXY.get());
        this.withExistingParentBlock(ModBlocks.NULLSIDED_FLUID_PROXY.get());
        this.withExistingParentBlock(ModBlocks.JUNCTION_FLUID_PROXY.get());
        this.withExistingParentBlock(ModBlocks.SIDED_JUNCTION_FLUID_PROXY.get());
        this.withExistingParentBlock(ModBlocks.FILTERED_FLUID_PROXY.get());
        this.withExistingParentBlock(ModBlocks.MERGER_FLUID_PROXY.get());

        this.withExistingParentBlock(ModBlocks.ENERGY_PROXY.get());
        this.withExistingParentBlock(ModBlocks.JUNCTION_ENERGY_PROXY.get());
        this.withExistingParentBlock(ModBlocks.MERGER_ENERGY_PROXY.get());
    }

    public void withExistingParentBlock(Block block){
        ResourceLocation registryName = BuiltInRegistries.BLOCK.getKey(block);
        this.withExistingParent(registryName.getPath(),
                ResourceLocation.fromNamespaceAndPath(registryName.getNamespace(), "block/" + registryName.getPath()));
    }
}
