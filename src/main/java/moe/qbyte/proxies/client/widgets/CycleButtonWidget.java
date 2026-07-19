package moe.qbyte.proxies.client.widgets;

import moe.qbyte.proxies.Proxies;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class CycleButtonWidget extends Button {
    public static final Identifier COMMON_ATLAS_LOCATION = Identifier.fromNamespaceAndPath(Proxies.MODID, "textures/gui/common_atlas.png");

    private Identifier iconTexture = CycleButtonWidget.COMMON_ATLAS_LOCATION;
    private int segmentIndex = 0;
    private int segmentBaseOffsetX = 0;
    private int segmentBaseOffsetY = 0;
    private int segmentDeltaX = 16;
    private int segmentDeltaY = 16;

    public CycleButtonWidget(int x, int y, Component title, OnPress pressedAction) {
        super(x, y, 18, 18, title, pressedAction, DEFAULT_NARRATION);
    }

    public CycleButtonWidget setTextureData(Identifier iconTexture, int segmentBaseOffsetX, int segmentBaseOffsetY){
        this.setTextureData(iconTexture, segmentBaseOffsetX, segmentBaseOffsetY, 16, 0);
        return this;
    }

    public void setTextureData(Identifier iconTexture, int segmentBaseOffsetX, int segmentBaseOffsetY, int segmentDeltaX, int segmentDeltaY){
        this.iconTexture = iconTexture;
        this.segmentBaseOffsetX = segmentBaseOffsetX;
        this.segmentBaseOffsetY = segmentBaseOffsetY;
        this.segmentDeltaX = segmentDeltaX;
        this.segmentDeltaY = segmentDeltaY;
    }

    public int getSegmentIndex(){
        return this.segmentIndex;
    }
    public void setSegmentIndex(int index){
        this.segmentIndex = index;
    }

    @Override
    protected void renderContents(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        // button frame from the shared atlas; rows match the old vanilla
        // disabled/normal/hovered strip layout
        int row = !this.active ? 0 : (this.isHoveredOrFocused() ? 2 : 1);
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, COMMON_ATLAS_LOCATION, this.getX(), this.getY(), 80, row * 18, 18, 18, 256, 256);
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, this.iconTexture, this.getX()+1, this.getY()+1,
                this.segmentBaseOffsetX + this.segmentDeltaX * this.getSegmentIndex(),
                this.segmentBaseOffsetY + this.segmentDeltaY * this.getSegmentIndex(),
                16, 16, 256, 256);
    }
}
