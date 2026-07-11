package moe.qbyte.proxies.client;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.client.guis.FilteredItemProxyScreen;
import moe.qbyte.proxies.common.menus.ModMenus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = Proxies.MODID, dist = Dist.CLIENT)
public class ProxiesClient {
    public ProxiesClient(IEventBus modBus, ModContainer container) {
        // free config UI for the server config (editable in singleplayer / as op)
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

        modBus.addListener(ProxiesClient::registerScreens);
    }

    private static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenus.FILTERED_CAPABILITY_PROXY.get(), FilteredItemProxyScreen::new);
    }
}
