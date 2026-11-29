
package com.nivex.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HudManager {

    private final List<HudElement> elements = new ArrayList<>();

    public void register(HudElement element) {
        elements.add(element);
    }

    public List<HudElement> getElements() {
        return Collections.unmodifiableList(elements);
    }

    public HudElement getElement(String name) {
        return elements.stream()
                .filter(element ->
                    element.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public void render(
            GuiGraphics graphics,
            Minecraft minecraft
    ) {
        for (HudElement element : elements) {
            if (element.isEnabled()) {
                element.render(graphics, minecraft);
            }
        }
    }
}
