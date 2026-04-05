package com.thehappymcrealm.happyclient.hud;

import net.minecraft.client.util.math.MatrixStack;

public abstract class HudElement {

    protected int x, y;
    protected int width, height;
    protected boolean enabled;
    protected boolean dragging;
    protected int dragOffsetX, dragOffsetY;

    public HudElement(int defaultX, int defaultY, int defaultWidth, int defaultHeight) {
        this.x = defaultX;
        this.y = defaultY;
        this.width = defaultWidth;
        this.height = defaultHeight;
        this.enabled = true;
        this.dragging = false;
    }

    public abstract void render(MatrixStack matrixStack, float tickDelta);

    public void renderOutline(MatrixStack matrixStack) {
        // Draw outline
        // Use RenderUtils.drawRect or something
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public boolean isDragging() {
        return dragging;
    }

    public void setDragging(boolean dragging) {
        this.dragging = dragging;
    }

    public void startDrag(int mouseX, int mouseY) {
        dragging = true;
        dragOffsetX = mouseX - x;
        dragOffsetY = mouseY - y;
    }

    public void drag(int mouseX, int mouseY) {
        if (dragging) {
            x = mouseX - dragOffsetX;
            y = mouseY - dragOffsetY;
        }
    }

    public void stopDrag() {
        dragging = false;
    }

    public boolean isMouseOver(int mouseX, int mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
}