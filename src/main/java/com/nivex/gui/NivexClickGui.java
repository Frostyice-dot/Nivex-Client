
package com.nivex.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class NivexClickGui extends Screen {

    public NivexClickGui() {
        super(Component.literal("Nivex Client"));
    }

    @Override
    public void render(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);

        int centerX = this.width / 2;
        int centerY = this.height / 2;

        int panelWidth = 420;
        int panelHeight = 260;

        int left = centerX - panelWidth / 2;
        int top = centerY - panelHeight / 2;
        int right = left + panelWidth;
        int bottom = top + panelHeight;

        // Main dark panel
        graphics.fill(
            left,
            top,
            right,
            bottom,
            0xE6101010
        );

        // Grayscale header
        graphics.fillGradient(
            left,
            top,
            right,
            top + 3,
            0xFFFFFFFF,
            0xFF777777
        );

        // Title
        graphics.drawString(
            this.font,
            "NIVEX CLIENT",
            left + 16,
            top + 16,
            0xFFFFFFFF
        );

        // Subtitle
        graphics.drawString(
            this.font,
            "1.21.11 | CLIENT MENU",
            left + 16,
            top + 30,
            0xFFAAAAAA
        );

        // Category navigation
        String[] categories = {
            "Combat",
            "Movement",
            "Player",
            "Visuals",
            "World",
            "Misc",
            "Performance"
        };

        int categoryY = top + 65;

        for (int i = 0; i < categories.length; i++) {
            graphics.drawString(
                this.font,
                categories[i],
                left + 18,
                categoryY + (i * 20),
                0xFFFFFFFF
            );
        }

        // Main content area
        graphics.fill(
            left + 125,
            top + 55,
            right - 12,
            bottom - 15,
            0xFF1D1D1D
        );

        graphics.drawString(
            this.font,
            "Welcome to Nivex",
            left + 140,
            top + 75,
            0xFFFFFFFF
        );

        graphics.drawString(
            this.font,
            "Your client interface is ready.",
            left + 140,
            top + 92,
            0xFFAAAAAA
        );

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
