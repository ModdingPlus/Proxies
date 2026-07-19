package moe.qbyte.proxies.data;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.common.blocks.ModBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

/**
 * Replaces the old BlockStateProvider/ItemModelProvider pair; the unified
 * vanilla ModelProvider generates blockstates, models and the new client
 * item definitions in one go (block items are picked up automatically).
 */
public class ModModelProvider extends ModelProvider {

    public ModModelProvider(PackOutput output) {
        super(output, Proxies.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        this.simpleDirectionalBlock(blockModels, ModBlocks.ITEM_PROXY.get());
        this.simpleDirectionalBlock(blockModels, ModBlocks.SIDED_ITEM_PROXY.get());
        this.simpleDirectionalBlock(blockModels, ModBlocks.NULLSIDED_ITEM_PROXY.get());
        blockModels.createTrivialCube(ModBlocks.JUNCTION_ITEM_PROXY.get());
        blockModels.createTrivialCube(ModBlocks.SIDED_JUNCTION_ITEM_PROXY.get());
        this.simpleDirectionalBlock(blockModels, ModBlocks.FILTERED_ITEM_PROXY.get());
        this.simpleDirectionalBlock(blockModels, ModBlocks.MERGER_ITEM_PROXY.get());

        this.simpleDirectionalBlock(blockModels, ModBlocks.FLUID_PROXY.get());
        this.simpleDirectionalBlock(blockModels, ModBlocks.SIDED_FLUID_PROXY.get());
        this.simpleDirectionalBlock(blockModels, ModBlocks.NULLSIDED_FLUID_PROXY.get());
        blockModels.createTrivialCube(ModBlocks.JUNCTION_FLUID_PROXY.get());
        blockModels.createTrivialCube(ModBlocks.SIDED_JUNCTION_FLUID_PROXY.get());
        this.simpleDirectionalBlock(blockModels, ModBlocks.FILTERED_FLUID_PROXY.get());
        this.simpleDirectionalBlock(blockModels, ModBlocks.MERGER_FLUID_PROXY.get());

        this.simpleDirectionalBlock(blockModels, ModBlocks.ENERGY_PROXY.get());
        blockModels.createTrivialCube(ModBlocks.JUNCTION_ENERGY_PROXY.get());
        this.simpleDirectionalBlock(blockModels, ModBlocks.MERGER_ENERGY_PROXY.get());
    }

    /** cube_bottom_top model dispatched over all six FACING directions. */
    public void simpleDirectionalBlock(BlockModelGenerators blockModels, Block block){
        TextureMapping mapping = new TextureMapping()
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block, "_side"))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(block, "_bottom"))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_top"));
        Identifier model = ModelTemplates.CUBE_BOTTOM_TOP.create(block, mapping, blockModels.modelOutput);
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block, BlockModelGenerators.plainVariant(model))
                .with(BlockModelGenerators.ROTATIONS_COLUMN_WITH_FACING));
    }
}
