package moe.qbyte.proxies.client.widgets;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.api.filtering.FilterSettings;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public class FilterSettingsNBTFilteringButtonWidget extends CycleButtonWidget {
    private static final Component TITLE = Component.translatable("tooltip."+ Proxies.MODID +".toggle_nbt_filtering");
    private static final Component TOOLTIP_MATCH_NBT = Component.translatable("tooltip."+ Proxies.MODID +".match_nbt");
    private static final Component TOOLTIP_IGNORE_NBT = Component.translatable("tooltip."+ Proxies.MODID +".ignore_nbt");
    private final FilterSettings filterSettings;

    public FilterSettingsNBTFilteringButtonWidget(FilterSettings filterSettings, int x, int y, Consumer<FilterSettingsNBTFilteringButtonWidget> pressedAction) {
        super(x, y, TITLE, (button)->pressedAction.accept((FilterSettingsNBTFilteringButtonWidget)button));
        this.filterSettings = filterSettings;
        this.setTextureData(CycleButtonWidget.COMMON_ATLAS_LOCATION, 0, 80);
    }

    @Override
    protected void renderContents(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.setTooltip(Tooltip.create(this.filterSettings.isIgnoreNBT()? TOOLTIP_IGNORE_NBT : TOOLTIP_MATCH_NBT));
        super.renderContents(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public int getSegmentIndex() {
        return this.filterSettings.isIgnoreNBT()?1:0;
    }

}
