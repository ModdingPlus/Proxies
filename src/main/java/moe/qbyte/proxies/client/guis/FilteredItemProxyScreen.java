package moe.qbyte.proxies.client.guis;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.api.filtering.FilterSettings;
import moe.qbyte.proxies.client.widgets.FilterSettingsModeButtonWidget;
import moe.qbyte.proxies.client.widgets.FilterSettingsNBTFilteringButtonWidget;
import moe.qbyte.proxies.common.blockentities.filters.FilteredFluidProxyBlockEntity;
import moe.qbyte.proxies.common.menus.FilteredCapabilityProxyMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class FilteredItemProxyScreen extends AbstractContainerScreen<FilteredCapabilityProxyMenu> {

    private static final Identifier GUI = Identifier.fromNamespaceAndPath(Proxies.MODID, "textures/gui/container/filtered_capability_proxy.png");
    private static final Identifier GUI_FLUID = Identifier.fromNamespaceAndPath(Proxies.MODID, "textures/gui/container/filtered_fluid_proxy.png");

    public FilteredItemProxyScreen(FilteredCapabilityProxyMenu menu, Inventory inv, Component name) {
        super(menu, inv, name);
        this.imageWidth = 176;
        this.imageHeight = 132;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    protected void init() {
        super.init();
        this.addRenderableWidget(new FilterSettingsModeButtonWidget(this.menu.getFilterSettings(), this.leftPos+this.imageWidth-8-17, this.topPos+17, (button)->{
            this.menu.getFilterSettings().toggleMode();
            this.syncFilterSettings(this.menu.getFilterSettings());
        }));
        this.addRenderableWidget(new FilterSettingsNBTFilteringButtonWidget(this.menu.getFilterSettings(), this.leftPos+this.imageWidth-8-17-20, this.topPos+17, (button)->{
            this.menu.getFilterSettings().toggleIgnoreTags();
            this.syncFilterSettings(this.menu.getFilterSettings());
        }));
    }

    public void syncFilterSettings(FilterSettings filterSettings){
        // same trick as the 1.16 version: ride the vanilla enchant-button packet
        if(this.minecraft!=null && this.minecraft.gameMode!=null)
            this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, filterSettings.toNumber());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        Identifier texture = this.menu.getBlockEntity() instanceof FilteredFluidProxyBlockEntity ? GUI_FLUID : GUI;
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
    }
}
