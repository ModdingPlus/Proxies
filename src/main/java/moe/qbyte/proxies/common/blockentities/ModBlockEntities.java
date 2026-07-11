package moe.qbyte.proxies.common.blockentities;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.api.SideMapping;
import moe.qbyte.proxies.common.blockentities.filters.FilteredFluidProxyBlockEntity;
import moe.qbyte.proxies.common.blockentities.filters.FilteredItemProxyBlockEntity;
import moe.qbyte.proxies.common.blockentities.mergers.MergerEnergyProxyBlockEntity;
import moe.qbyte.proxies.common.blockentities.mergers.MergerFluidProxyBlockEntity;
import moe.qbyte.proxies.common.blockentities.mergers.MergerItemProxyBlockEntity;
import moe.qbyte.proxies.common.blocks.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Proxies.MODID);

    public static final Supplier<BlockEntityType<GenericCapabilityProxyBlockEntity>> ITEM_PROXY = BLOCK_ENTITIES.register("item_proxy",
            () -> BlockEntityType.Builder.<GenericCapabilityProxyBlockEntity>of(
                    (pos, state) -> new GenericCapabilityProxyBlockEntity(ModBlockEntities.ITEM_PROXY.get(), pos, state, SideMapping.REGULAR, Capabilities.ItemHandler.BLOCK),
                    ModBlocks.ITEM_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<GenericCapabilityProxyBlockEntity>> SIDED_ITEM_PROXY = BLOCK_ENTITIES.register("sided_item_proxy",
            () -> BlockEntityType.Builder.<GenericCapabilityProxyBlockEntity>of(
                    (pos, state) -> new GenericCapabilityProxyBlockEntity(ModBlockEntities.SIDED_ITEM_PROXY.get(), pos, state, SideMapping.SIDED, Capabilities.ItemHandler.BLOCK),
                    ModBlocks.SIDED_ITEM_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<GenericCapabilityProxyBlockEntity>> NULLSIDED_ITEM_PROXY = BLOCK_ENTITIES.register("nullsided_item_proxy",
            () -> BlockEntityType.Builder.<GenericCapabilityProxyBlockEntity>of(
                    (pos, state) -> new GenericCapabilityProxyBlockEntity(ModBlockEntities.NULLSIDED_ITEM_PROXY.get(), pos, state, SideMapping.NULLSIDED, Capabilities.ItemHandler.BLOCK),
                    ModBlocks.NULLSIDED_ITEM_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<GenericCapabilityProxyBlockEntity>> JUNCTION_ITEM_PROXY = BLOCK_ENTITIES.register("junction_item_proxy",
            () -> BlockEntityType.Builder.<GenericCapabilityProxyBlockEntity>of(
                    (pos, state) -> new GenericCapabilityProxyBlockEntity(ModBlockEntities.JUNCTION_ITEM_PROXY.get(), pos, state, SideMapping.JUNCTION, Capabilities.ItemHandler.BLOCK),
                    ModBlocks.JUNCTION_ITEM_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<GenericCapabilityProxyBlockEntity>> SIDED_JUNCTION_ITEM_PROXY = BLOCK_ENTITIES.register("sided_junction_item_proxy",
            () -> BlockEntityType.Builder.<GenericCapabilityProxyBlockEntity>of(
                    (pos, state) -> new GenericCapabilityProxyBlockEntity(ModBlockEntities.SIDED_JUNCTION_ITEM_PROXY.get(), pos, state, SideMapping.SIDED_JUNCTION, Capabilities.ItemHandler.BLOCK),
                    ModBlocks.SIDED_JUNCTION_ITEM_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<FilteredItemProxyBlockEntity>> FILTERED_ITEM_PROXY = BLOCK_ENTITIES.register("filtered_item_proxy",
            () -> BlockEntityType.Builder.<FilteredItemProxyBlockEntity>of(
                    (pos, state) -> new FilteredItemProxyBlockEntity(ModBlockEntities.FILTERED_ITEM_PROXY.get(), pos, state),
                    ModBlocks.FILTERED_ITEM_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<MergerItemProxyBlockEntity>> MERGER_ITEM_PROXY = BLOCK_ENTITIES.register("merger_item_proxy",
            () -> BlockEntityType.Builder.<MergerItemProxyBlockEntity>of(
                    (pos, state) -> new MergerItemProxyBlockEntity(ModBlockEntities.MERGER_ITEM_PROXY.get(), pos, state),
                    ModBlocks.MERGER_ITEM_PROXY.get()).build(null));

    public static final Supplier<BlockEntityType<GenericCapabilityProxyBlockEntity>> FLUID_PROXY = BLOCK_ENTITIES.register("fluid_proxy",
            () -> BlockEntityType.Builder.<GenericCapabilityProxyBlockEntity>of(
                    (pos, state) -> new GenericCapabilityProxyBlockEntity(ModBlockEntities.FLUID_PROXY.get(), pos, state, SideMapping.REGULAR, Capabilities.FluidHandler.BLOCK),
                    ModBlocks.FLUID_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<GenericCapabilityProxyBlockEntity>> SIDED_FLUID_PROXY = BLOCK_ENTITIES.register("sided_fluid_proxy",
            () -> BlockEntityType.Builder.<GenericCapabilityProxyBlockEntity>of(
                    (pos, state) -> new GenericCapabilityProxyBlockEntity(ModBlockEntities.SIDED_FLUID_PROXY.get(), pos, state, SideMapping.SIDED, Capabilities.FluidHandler.BLOCK),
                    ModBlocks.SIDED_FLUID_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<GenericCapabilityProxyBlockEntity>> NULLSIDED_FLUID_PROXY = BLOCK_ENTITIES.register("nullsided_fluid_proxy",
            () -> BlockEntityType.Builder.<GenericCapabilityProxyBlockEntity>of(
                    (pos, state) -> new GenericCapabilityProxyBlockEntity(ModBlockEntities.NULLSIDED_FLUID_PROXY.get(), pos, state, SideMapping.NULLSIDED, Capabilities.FluidHandler.BLOCK),
                    ModBlocks.NULLSIDED_FLUID_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<GenericCapabilityProxyBlockEntity>> JUNCTION_FLUID_PROXY = BLOCK_ENTITIES.register("junction_fluid_proxy",
            () -> BlockEntityType.Builder.<GenericCapabilityProxyBlockEntity>of(
                    (pos, state) -> new GenericCapabilityProxyBlockEntity(ModBlockEntities.JUNCTION_FLUID_PROXY.get(), pos, state, SideMapping.JUNCTION, Capabilities.FluidHandler.BLOCK),
                    ModBlocks.JUNCTION_FLUID_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<GenericCapabilityProxyBlockEntity>> SIDED_JUNCTION_FLUID_PROXY = BLOCK_ENTITIES.register("sided_junction_fluid_proxy",
            () -> BlockEntityType.Builder.<GenericCapabilityProxyBlockEntity>of(
                    (pos, state) -> new GenericCapabilityProxyBlockEntity(ModBlockEntities.SIDED_JUNCTION_FLUID_PROXY.get(), pos, state, SideMapping.SIDED_JUNCTION, Capabilities.FluidHandler.BLOCK),
                    ModBlocks.SIDED_JUNCTION_FLUID_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<FilteredFluidProxyBlockEntity>> FILTERED_FLUID_PROXY = BLOCK_ENTITIES.register("filtered_fluid_proxy",
            () -> BlockEntityType.Builder.<FilteredFluidProxyBlockEntity>of(
                    (pos, state) -> new FilteredFluidProxyBlockEntity(ModBlockEntities.FILTERED_FLUID_PROXY.get(), pos, state),
                    ModBlocks.FILTERED_FLUID_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<MergerFluidProxyBlockEntity>> MERGER_FLUID_PROXY = BLOCK_ENTITIES.register("merger_fluid_proxy",
            () -> BlockEntityType.Builder.<MergerFluidProxyBlockEntity>of(
                    (pos, state) -> new MergerFluidProxyBlockEntity(ModBlockEntities.MERGER_FLUID_PROXY.get(), pos, state),
                    ModBlocks.MERGER_FLUID_PROXY.get()).build(null));

    public static final Supplier<BlockEntityType<GenericCapabilityProxyBlockEntity>> ENERGY_PROXY = BLOCK_ENTITIES.register("energy_proxy",
            () -> BlockEntityType.Builder.<GenericCapabilityProxyBlockEntity>of(
                    (pos, state) -> new GenericCapabilityProxyBlockEntity(ModBlockEntities.ENERGY_PROXY.get(), pos, state, SideMapping.REGULAR, Capabilities.EnergyStorage.BLOCK),
                    ModBlocks.ENERGY_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<GenericCapabilityProxyBlockEntity>> JUNCTION_ENERGY_PROXY = BLOCK_ENTITIES.register("junction_energy_proxy",
            () -> BlockEntityType.Builder.<GenericCapabilityProxyBlockEntity>of(
                    (pos, state) -> new GenericCapabilityProxyBlockEntity(ModBlockEntities.JUNCTION_ENERGY_PROXY.get(), pos, state, SideMapping.JUNCTION, Capabilities.EnergyStorage.BLOCK),
                    ModBlocks.JUNCTION_ENERGY_PROXY.get()).build(null));
    public static final Supplier<BlockEntityType<MergerEnergyProxyBlockEntity>> MERGER_ENERGY_PROXY = BLOCK_ENTITIES.register("merger_energy_proxy",
            () -> BlockEntityType.Builder.<MergerEnergyProxyBlockEntity>of(
                    (pos, state) -> new MergerEnergyProxyBlockEntity(ModBlockEntities.MERGER_ENERGY_PROXY.get(), pos, state),
                    ModBlocks.MERGER_ENERGY_PROXY.get()).build(null));
}
