
package com.nivex.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class HudEditorScreen extends Screen {

    private HudElement selectedElement;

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

        for (HudElement element :
                com.nivex.NivexClient.HUD_MANAGER.getElements()) {

            if (!element.isEnabled()) {
                continue;
            }

            int x = element.getX();
            int y = element.getY();

            int width = Math.max(60, font.width(element.getName()) + 20);
            int height = 18;

            graphics.renderOutline(
                x - 3,
                y - 3,
                width,
                height,
                element == selectedElement
                    ? 0xFFFFFFFF
                    : 0xFF888888
            );

            graphics.drawString(
                font,
                element.getName(),
                x,
                y - 14,
                0xFFAAAAAA
            );
        }

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseClicked(
            MouseButtonEvent event,
            boolean isDoubleClick
    ) {
        if (event.button() == 0) {
            double mouseX = event.x();
            double mouseY = event.y();

            for (HudElement element :
                    com.nivex.NivexClient.HUD_MANAGER.getElements()) {

                if (!element.isEnabled()) {
                    continue;
                }

                int x = element.getX() - 3;
                int y = element.getY() - 3;
                int width = Math.max(60, font.width(element.getName()) + 20);
                int height = 18;

                if (mouseX >= x && mouseX <= x + width &&
                    mouseY >= y && mouseY <= y + height) {

                    selectedElement = element;
                    element.startDragging(mouseX, mouseY);
                    return true;
                }
            }
        }

        return super.mouseClicked(event, isDoubleClick);
    }

    @Override
    public boolean mouseDragged(
            MouseButtonEvent event,
            double dragX,
            double dragY
    ) {
        if (selectedElement != null &&
            selectedElement.isDragging() &&
            event.button() == 0) {

            selectedElement.drag(event.x(), event.y());
            return true;
        }

        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (event.button() == 0 && selectedElement != null) {
            selectedElement.stopDragging();
            selectedElement = null;
        }

        return super.mouseReleased(event);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
