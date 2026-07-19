package moe.qbyte.proxies.client.widgets;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.api.filtering.FilterSettings;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public class FilterSettingsModeButtonWidget extends CycleButtonWidget {
    private static final Component TITLE = Component.translatable("tooltip."+ Proxies.MODID +".toggle_whitelist");
    private static final Component TOOLTIP_WHITELIST = Component.translatable("tooltip."+ Proxies.MODID +".whitelist");
    private static final Component TOOLTIP_BLACKLIST = Component.translatable("tooltip."+ Proxies.MODID +".blacklist");
    private final FilterSettings filterSettings;

    public FilterSettingsModeButtonWidget(FilterSettings filterSettings, int x, int y, Consumer<FilterSettingsModeButtonWidget> pressedAction) {
        super(x, y, TITLE, (button)->pressedAction.accept((FilterSettingsModeButtonWidget)button));
        this.filterSettings = filterSettings;
        this.setTextureData(CycleButtonWidget.COMMON_ATLAS_LOCATION, 0, 0);
    }

    @Override
    protected void renderContents(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.setTooltip(Tooltip.create(this.filterSettings.isWhitelist()?TOOLTIP_WHITELIST:TOOLTIP_BLACKLIST));
        super.renderContents(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public int getSegmentIndex() {
        return this.filterSettings.isWhitelist()?0:1;
    }

}
