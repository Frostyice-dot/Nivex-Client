
package com.nivex.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class HudEditorScreen extends Screen {

    public HudEditorScreen() {
        super(Component.literal("Nivex HUD Editor"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = this.height / 2 - 65;

        HudManager manager = com.nivex.NivexClient.HUD_MANAGER;

        for (HudElement element : manager.getElements()) {
            addRenderableWidget(
                Button.builder(
                    getLabel(element),
                    button -> {
                        element.setEnabled(!element.isEnabled());
                        button.setMessage(getLabel(element));
                    }
                )
                .bounds(centerX - 90, startY, 180, 20)
                .build()
            );

            startY += 25;
        }

        addRenderableWidget(
            Button.builder(
                Component.literal("Done"),
                button -> Minecraft.getInstance().setScreen(null)
            )
            .bounds(centerX - 90, startY + 5, 180, 20)
            .build()
        );
    }

    private Component getLabel(HudElement element) {
        return Component.literal(
            element.getName() + " [" +
            (element.isEnabled() ? "ON" : "OFF") + "]"
        );
    }

    @Override
    public void render(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {
        renderBackground(graphics, mouseX, mouseY, partialTick);

        int centerX = this.width / 2;
        int centerY = this.height / 2;

        graphics.fill(
            centerX - 110,
            centerY - 95,
            centerX + 110,
            centerY + 100,
            0xF0101010
        );

        graphics.fillGradient(
            centerX - 110,
            centerY - 95,
            centerX + 110,
            centerY - 92,
            0xFFFFFFFF,
            0xFF777777
        );

        graphics.drawCenteredString(
            font,
            "NIVEX HUD EDITOR",
            centerX,
            centerY - 82,
            0xFFFFFFFF
        );

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
