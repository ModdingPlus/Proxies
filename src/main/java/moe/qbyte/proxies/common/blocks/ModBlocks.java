package moe.qbyte.proxies.common.blocks;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.common.blockentities.ModBlockEntities;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Proxies.MODID);

    private static BlockBehaviour.Properties props() {
        return BlockBehaviour.Properties.ofFullCopy(Blocks.CRAFTING_TABLE);
    }

    public static final DeferredBlock<Block> ITEM_PROXY = BLOCKS.register("item_proxy", () -> new CapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.ITEM_PROXY.get().create(pos, state)));
    public static final DeferredBlock<Block> SIDED_ITEM_PROXY = BLOCKS.register("sided_item_proxy", () -> new CapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.SIDED_ITEM_PROXY.get().create(pos, state)));
    public static final DeferredBlock<Block> NULLSIDED_ITEM_PROXY = BLOCKS.register("nullsided_item_proxy", () -> new CapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.NULLSIDED_ITEM_PROXY.get().create(pos, state)));
    public static final DeferredBlock<Block> JUNCTION_ITEM_PROXY = BLOCKS.register("junction_item_proxy", () -> new JunctionCapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.JUNCTION_ITEM_PROXY.get().create(pos, state)));
    public static final DeferredBlock<Block> SIDED_JUNCTION_ITEM_PROXY = BLOCKS.register("sided_junction_item_proxy", () -> new JunctionCapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.SIDED_JUNCTION_ITEM_PROXY.get().create(pos, state)));
    public static final DeferredBlock<Block> FILTERED_ITEM_PROXY = BLOCKS.register("filtered_item_proxy", () -> new FilteredCapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.FILTERED_ITEM_PROXY.get().create(pos, state)));
    public static final DeferredBlock<Block> MERGER_ITEM_PROXY = BLOCKS.register("merger_item_proxy", () -> new MergerCapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.MERGER_ITEM_PROXY.get().create(pos, state)));

    public static final DeferredBlock<Block> FLUID_PROXY = BLOCKS.register("fluid_proxy", () -> new CapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.FLUID_PROXY.get().create(pos, state)));
    public static final DeferredBlock<Block> SIDED_FLUID_PROXY = BLOCKS.register("sided_fluid_proxy", () -> new CapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.SIDED_FLUID_PROXY.get().create(pos, state)));
    public static final DeferredBlock<Block> NULLSIDED_FLUID_PROXY = BLOCKS.register("nullsided_fluid_proxy", () -> new CapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.NULLSIDED_FLUID_PROXY.get().create(pos, state)));
    public static final DeferredBlock<Block> JUNCTION_FLUID_PROXY = BLOCKS.register("junction_fluid_proxy", () -> new JunctionCapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.JUNCTION_FLUID_PROXY.get().create(pos, state)));
    public static final DeferredBlock<Block> SIDED_JUNCTION_FLUID_PROXY = BLOCKS.register("sided_junction_fluid_proxy", () -> new JunctionCapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.SIDED_JUNCTION_FLUID_PROXY.get().create(pos, state)));
    public static final DeferredBlock<Block> FILTERED_FLUID_PROXY = BLOCKS.register("filtered_fluid_proxy", () -> new FilteredCapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.FILTERED_FLUID_PROXY.get().create(pos, state)));
    // NOTE: the 1.16 version accidentally created the ITEM merger block entity here; fixed in the port
    public static final DeferredBlock<Block> MERGER_FLUID_PROXY = BLOCKS.register("merger_fluid_proxy", () -> new MergerCapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.MERGER_FLUID_PROXY.get().create(pos, state)));

    public static final DeferredBlock<Block> ENERGY_PROXY = BLOCKS.register("energy_proxy", () -> new CapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.ENERGY_PROXY.get().create(pos, state)));
    public static final DeferredBlock<Block> JUNCTION_ENERGY_PROXY = BLOCKS.register("junction_energy_proxy", () -> new JunctionCapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.JUNCTION_ENERGY_PROXY.get().create(pos, state)));
    public static final DeferredBlock<Block> MERGER_ENERGY_PROXY = BLOCKS.register("merger_energy_proxy", () -> new MergerCapabilityProxyBlock(props(), (pos, state) -> ModBlockEntities.MERGER_ENERGY_PROXY.get().create(pos, state)));
}
