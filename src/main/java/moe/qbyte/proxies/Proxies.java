package moe.qbyte.proxies;

import moe.qbyte.proxies.api.CapabilityProxyBlockEntity;
import moe.qbyte.proxies.common.blockentities.ModBlockEntities;
import moe.qbyte.proxies.common.blocks.ModBlocks;
import moe.qbyte.proxies.common.items.ModCreativeTabs;
import moe.qbyte.proxies.common.items.ModItems;
import moe.qbyte.proxies.common.menus.ModMenus;
import moe.qbyte.proxies.configuration.ServerConfiguration;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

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
    }

    private void registerCapabilities(RegisterCapabilitiesEvent event) {
        registerProxy(event, Capabilities.ItemHandler.BLOCK, ModBlockEntities.ITEM_PROXY);
        registerProxy(event, Capabilities.ItemHandler.BLOCK, ModBlockEntities.SIDED_ITEM_PROXY);
        registerProxy(event, Capabilities.ItemHandler.BLOCK, ModBlockEntities.NULLSIDED_ITEM_PROXY);
        registerProxy(event, Capabilities.ItemHandler.BLOCK, ModBlockEntities.JUNCTION_ITEM_PROXY);
        registerProxy(event, Capabilities.ItemHandler.BLOCK, ModBlockEntities.SIDED_JUNCTION_ITEM_PROXY);
        registerProxy(event, Capabilities.ItemHandler.BLOCK, ModBlockEntities.FILTERED_ITEM_PROXY);
        registerProxy(event, Capabilities.ItemHandler.BLOCK, ModBlockEntities.MERGER_ITEM_PROXY);

        registerProxy(event, Capabilities.FluidHandler.BLOCK, ModBlockEntities.FLUID_PROXY);
        registerProxy(event, Capabilities.FluidHandler.BLOCK, ModBlockEntities.SIDED_FLUID_PROXY);
        registerProxy(event, Capabilities.FluidHandler.BLOCK, ModBlockEntities.NULLSIDED_FLUID_PROXY);
        registerProxy(event, Capabilities.FluidHandler.BLOCK, ModBlockEntities.JUNCTION_FLUID_PROXY);
        registerProxy(event, Capabilities.FluidHandler.BLOCK, ModBlockEntities.SIDED_JUNCTION_FLUID_PROXY);
        registerProxy(event, Capabilities.FluidHandler.BLOCK, ModBlockEntities.FILTERED_FLUID_PROXY);
        registerProxy(event, Capabilities.FluidHandler.BLOCK, ModBlockEntities.MERGER_FLUID_PROXY);

        registerProxy(event, Capabilities.EnergyStorage.BLOCK, ModBlockEntities.ENERGY_PROXY);
        registerProxy(event, Capabilities.EnergyStorage.BLOCK, ModBlockEntities.JUNCTION_ENERGY_PROXY);
        registerProxy(event, Capabilities.EnergyStorage.BLOCK, ModBlockEntities.MERGER_ENERGY_PROXY);
    }

    private static <T, BE extends CapabilityProxyBlockEntity> void registerProxy(RegisterCapabilitiesEvent event, BlockCapability<T, Direction> capability, Supplier<BlockEntityType<BE>> type) {
        event.registerBlockEntity(capability, type.get(), (blockEntity, side) -> blockEntity.getProxiedCapability(capability, side));
    }
}
