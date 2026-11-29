
package com.nivex.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class KeystrokesHudElement extends HudElement {

    private static final int KEY_SIZE = 22;
    private static final int GAP = 3;

    public KeystrokesHudElement() {
        super("Keystrokes", 10, 55);
    }

    @Override
    public void render(
            GuiGraphics graphics,
            Minecraft minecraft
    ) {
        if (minecraft.options == null) {
            return;
        }

        int x = getX();
        int y = getY();

        drawKey(graphics, minecraft, "W",
            x + KEY_SIZE + GAP, y,
            minecraft.options.keyUp.isDown());

        drawKey(graphics, minecraft, "A",
            x, y + KEY_SIZE + GAP,
            minecraft.options.keyLeft.isDown());

        drawKey(graphics, minecraft, "S",
            x + KEY_SIZE + GAP, y + KEY_SIZE + GAP,
            minecraft.options.keyDown.isDown());

        drawKey(graphics, minecraft, "D",
            x + (KEY_SIZE + GAP) * 2, y + KEY_SIZE + GAP,
            minecraft.options.keyRight.isDown());

        drawKey(graphics, minecraft, "SPACE",
            x, y + (KEY_SIZE + GAP) * 2,
            minecraft.options.keyJump.isDown(),
            KEY_SIZE * 3 + GAP * 2, 16);

        drawKey(graphics, minecraft, "SHIFT",
            x, y + (KEY_SIZE + GAP) * 2 + 19,
            minecraft.options.keyShift.isDown(),
            KEY_SIZE * 3 + GAP * 2, 16);
    }

    private void drawKey(
            GuiGraphics graphics,
            Minecraft minecraft,
            String label,
            int x,
            int y,
            boolean pressed
    ) {
        drawKey(
            graphics, minecraft, label,
            x, y, pressed, KEY_SIZE, KEY_SIZE
        );
    }

    private void drawKey(
            GuiGraphics graphics,
            Minecraft minecraft,
            String label,
            int x,
            int y,
            boolean pressed,
            int width,
            int height
    ) {
        int background = pressed ? 0xFFE0E0E0 : 0xCC202020;
        int foreground = pressed ? 0xFF101010 : 0xFFFFFFFF;

        graphics.fill(
            x, y, x + width, y + height,
            background
        );

        graphics.renderOutline(
            x, y, width, height,
            0xFF888888
        );

        int textWidth = minecraft.font.width(label);
        int textX = x + (width - textWidth) / 2;
        int textY = y + (height - 8) / 2;

        graphics.drawString(
            minecraft.font,
            label,
            textX,
            textY,
            foreground,
            false
        );
    }
}
