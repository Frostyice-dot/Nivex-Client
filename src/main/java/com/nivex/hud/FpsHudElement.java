
package com.nivex.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FpsHudElement extends HudElement {

    public FpsHudElement() {
        super("FPS", 10, 10);
    }

    @Override
    public void render(
            GuiGraphics graphics,
            Minecraft minecraft
    ) {
        String text = "FPS: " + minecraft.getFps();

        graphics.drawString(
            minecraft.font,
            text,
            getX(),
            getY(),
            0xFFFFFFFF,
            true
        );
    }
}
