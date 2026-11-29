package com.nivex.hud;

public abstract class HudElement {

    private final String name;

    private int x;
    private int y;

    private boolean enabled = true;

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

    public abstract void render(
        net.minecraft.client.gui.GuiGraphics graphics,
        net.minecraft.client.Minecraft minecraft
    );
}

