package moe.qbyte.proxies.common.items;

import moe.qbyte.proxies.Proxies;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Proxies.MODID);

    public static final Supplier<CreativeModeTab> PROXIES = TABS.register("proxies", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.proxies"))
            .icon(() -> new ItemStack(ModItems.ITEM_PROXY.get()))
            .displayItems((parameters, output) -> ModItems.ITEMS.getEntries().forEach(entry -> output.accept(entry.get())))
            .build());
}
