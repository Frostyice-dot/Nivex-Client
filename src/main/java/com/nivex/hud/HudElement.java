
package com.nivex.hud;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Minecraft;

public abstract class HudElement {

    private final String name;

    private int x;
    private int y;

    private boolean enabled = true;
    private boolean dragging = false;

    private int dragOffsetX;
    private int dragOffsetY;

    public HudElement(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isDragging() {
        return dragging;
    }

    public void startDragging(double mouseX, double mouseY) {
        dragging = true;
        dragOffsetX = (int) mouseX - x;
        dragOffsetY = (int) mouseY - y;
    }

    public void drag(double mouseX, double mouseY) {
        if (!dragging) {
            return;
        }

        x = (int) mouseX - dragOffsetX;
        y = (int) mouseY - dragOffsetY;
    }

    public void stopDragging() {
        dragging = false;
    }

    public abstract void render(
        GuiGraphics graphics,
        Minecraft minecraft
    );
}
