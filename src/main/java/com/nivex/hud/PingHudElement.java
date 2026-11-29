package com.nivex.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;

public class PingHudElement extends HudElement {

    public PingHudElement() {
        super("Ping", 10, 40);
    }

    @Override
    public void render(
            GuiGraphics graphics,
            Minecraft minecraft
    ) {
        if (minecraft.player == null ||
            minecraft.getConnection() == null) {
            return;
        }

        PlayerInfo info = minecraft.getConnection()
                .getPlayerInfo(minecraft.player.getUUID());

        if (info == null) {
            return;
        }

        String text = "Ping: " + info.getLatency() + " ms";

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

