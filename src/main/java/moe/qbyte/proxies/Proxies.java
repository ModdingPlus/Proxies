package moe.qbyte.proxies;

import moe.qbyte.proxies.api.CapabilityProxyBlockEntity;
import moe.qbyte.proxies.common.blockentities.ModBlockEntities;
import moe.qbyte.proxies.common.blocks.ModBlocks;
import moe.qbyte.proxies.common.items.ModCreativeTabs;
import moe.qbyte.proxies.common.items.ModItems;
import moe.qbyte.proxies.common.menus.ModMenus;
import moe.qbyte.proxies.configuration.ServerConfiguration;
import moe.qbyte.proxies.data.ModBlockTagsProvider;
import moe.qbyte.proxies.data.ModItemTagsProvider;
import moe.qbyte.proxies.data.ModModelProvider;
import moe.qbyte.proxies.data.ModRecipeProvider;
import moe.qbyte.proxies.data.loot.ModBlockLootTables;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

@Mod(Proxies.MODID)
public class Proxies {
    public static final String MODID = "proxies";

    public Proxies(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.SERVER, ServerConfiguration.CONFIGURATION_SPEC);

        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modBus);
        ModCreativeTabs.TABS.register(modBus);
        ModMenus.MENUS.register(modBus);

        modBus.addListener(this::registerCapabilities);
        modBus.addListener(this::dataGen);
    }

    // the client data run has access to both asset and data generation, so a
    // single GatherDataEvent.Client listener covers every provider (the old
    // includeClient/includeServer toggles are gone with the datagen split)
    private void dataGen(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(true, new ModRecipeProvider.Runner(packOutput, lookupProvider));
        generator.addProvider(true, new ModBlockTagsProvider(packOutput, lookupProvider));
        generator.addProvider(true, new ModItemTagsProvider(packOutput, lookupProvider));
        generator.addProvider(true, new LootTableProvider(packOutput, Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTables::new, LootContextParamSets.BLOCK)), lookupProvider));

        generator.addProvider(true, new ModModelProvider(packOutput));
    }

    private void registerCapabilities(RegisterCapabilitiesEvent event) {
        registerProxy(event, Capabilities.Item.BLOCK, ModBlockEntities.ITEM_PROXY);
        registerProxy(event, Capabilities.Item.BLOCK, ModBlockEntities.SIDED_ITEM_PROXY);
        registerProxy(event, Capabilities.Item.BLOCK, ModBlockEntities.NULLSIDED_ITEM_PROXY);
        registerProxy(event, Capabilities.Item.BLOCK, ModBlockEntities.JUNCTION_ITEM_PROXY);
        registerProxy(event, Capabilities.Item.BLOCK, ModBlockEntities.SIDED_JUNCTION_ITEM_PROXY);
        registerProxy(event, Capabilities.Item.BLOCK, ModBlockEntities.FILTERED_ITEM_PROXY);
        registerProxy(event, Capabilities.Item.BLOCK, ModBlockEntities.MERGER_ITEM_PROXY);

        registerProxy(event, Capabilities.Fluid.BLOCK, ModBlockEntities.FLUID_PROXY);
        registerProxy(event, Capabilities.Fluid.BLOCK, ModBlockEntities.SIDED_FLUID_PROXY);
        registerProxy(event, Capabilities.Fluid.BLOCK, ModBlockEntities.NULLSIDED_FLUID_PROXY);
        registerProxy(event, Capabilities.Fluid.BLOCK, ModBlockEntities.JUNCTION_FLUID_PROXY);
        registerProxy(event, Capabilities.Fluid.BLOCK, ModBlockEntities.SIDED_JUNCTION_FLUID_PROXY);
        registerProxy(event, Capabilities.Fluid.BLOCK, ModBlockEntities.FILTERED_FLUID_PROXY);
        registerProxy(event, Capabilities.Fluid.BLOCK, ModBlockEntities.MERGER_FLUID_PROXY);

        registerProxy(event, Capabilities.Energy.BLOCK, ModBlockEntities.ENERGY_PROXY);
        registerProxy(event, Capabilities.Energy.BLOCK, ModBlockEntities.JUNCTION_ENERGY_PROXY);
        registerProxy(event, Capabilities.Energy.BLOCK, ModBlockEntities.MERGER_ENERGY_PROXY);
    }

    private static <T, BE extends CapabilityProxyBlockEntity> void registerProxy(RegisterCapabilitiesEvent event, BlockCapability<T, Direction> capability, Supplier<BlockEntityType<BE>> type) {
        event.registerBlockEntity(capability, type.get(), (blockEntity, side) -> blockEntity.getProxiedCapability(capability, side));
    }
}
