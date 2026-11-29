
package com.nivex.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;

public class CoordinatesHudElement extends HudElement {

    public CoordinatesHudElement() {
        super("Coordinates", 10, 25);
    }

    @Override
    public void render(
            GuiGraphics graphics,
            Minecraft minecraft
    ) {
        Player player = minecraft.player;

        if (player == null) {
            return;
        }

        String text = String.format(
            "XYZ: %.1f, %.1f, %.1f",
            player.getX(),
            player.getY(),
            player.getZ()
        );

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
