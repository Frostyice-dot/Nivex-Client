
package com.nivex.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class WatermarkHudElement extends HudElement {

    public WatermarkHudElement() {
        super("Watermark", 10, 10);
    }

    @Override
    public void render(
            GuiGraphics graphics,
            Minecraft minecraft
    ) {
        String title = "NIVEX";
        String version = "CLIENT 1.21.11";

        int x = getX();
        int y = getY();

        int width = 112;
        int height = 27;

        graphics.fill(
            x, y, x + width, y + height,
            0xD0101010
        );

        graphics.fillGradient(
            x, y, x + width, y + 2,
            0xFFFFFFFF, 0xFF777777
        );

        graphics.drawString(
            minecraft.font,
            title,
            x + 7,
            y + 6,
            0xFFFFFFFF,
            true
        );

        graphics.drawString(
            minecraft.font,
            version,
            x + 48,
            y + 9,
            0xFFAAAAAA,
            false
        );

        graphics.renderOutline(
            x, y, width, height,
            0xFF555555
        );
    }
}
