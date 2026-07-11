package moe.qbyte.proxies.common.menus;

import moe.qbyte.proxies.Proxies;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, Proxies.MODID);

    public static final Supplier<MenuType<FilteredCapabilityProxyMenu>> FILTERED_CAPABILITY_PROXY = MENUS.register(
            "filtered_capability_proxy",
            () -> IMenuTypeExtension.create((windowId, inv, data) ->
                    new FilteredCapabilityProxyMenu(windowId, inv.player.level(), data.readBlockPos(), inv, inv.player))
    );
}
