package moe.qbyte.proxies.data;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.common.blocks.ModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModBlockStatesProvider extends BlockStateProvider {

    public ModBlockStatesProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Proxies.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        this.simpleDirectionalBlock(ModBlocks.ITEM_PROXY.get());
        this.simpleDirectionalBlock(ModBlocks.SIDED_ITEM_PROXY.get());
        this.simpleDirectionalBlock(ModBlocks.NULLSIDED_ITEM_PROXY.get());
        this.simpleBlock(ModBlocks.JUNCTION_ITEM_PROXY.get());
        this.simpleBlock(ModBlocks.SIDED_JUNCTION_ITEM_PROXY.get());
        this.simpleDirectionalBlock(ModBlocks.FILTERED_ITEM_PROXY.get());
        this.simpleDirectionalBlock(ModBlocks.MERGER_ITEM_PROXY.get());

        this.simpleDirectionalBlock(ModBlocks.FLUID_PROXY.get());
        this.simpleDirectionalBlock(ModBlocks.SIDED_FLUID_PROXY.get());
        this.simpleDirectionalBlock(ModBlocks.NULLSIDED_FLUID_PROXY.get());
        this.simpleBlock(ModBlocks.JUNCTION_FLUID_PROXY.get());
        this.simpleBlock(ModBlocks.SIDED_JUNCTION_FLUID_PROXY.get());
        this.simpleDirectionalBlock(ModBlocks.FILTERED_FLUID_PROXY.get());
        this.simpleDirectionalBlock(ModBlocks.MERGER_FLUID_PROXY.get());

        this.simpleDirectionalBlock(ModBlocks.ENERGY_PROXY.get());
        this.simpleBlock(ModBlocks.JUNCTION_ENERGY_PROXY.get());
        this.simpleDirectionalBlock(ModBlocks.MERGER_ENERGY_PROXY.get());
    }

    public void simpleDirectionalBlock(Block block){
        this.directionalBlock(block, this.simpleCubeBottomTop(block));
    }

    public BlockModelBuilder simpleCubeBottomTop(Block block){
        ResourceLocation registryName = BuiltInRegistries.BLOCK.getKey(block);
        return this.models().cubeBottomTop(registryName.getPath(),
                ResourceLocation.fromNamespaceAndPath(registryName.getNamespace(), "block/" + registryName.getPath() + "_side"),
                ResourceLocation.fromNamespaceAndPath(registryName.getNamespace(), "block/" + registryName.getPath() + "_bottom"),
                ResourceLocation.fromNamespaceAndPath(registryName.getNamespace(), "block/" + registryName.getPath() + "_top"));
    }
}
