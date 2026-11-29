
package com.nivex.gui;

import com.nivex.Nivex;
import com.nivex.modules.Module;
import com.nivex.modules.ModuleCategory;
import com.nivex.settings.BooleanSetting;
import com.nivex.settings.ModeSetting;
import com.nivex.settings.NumberSetting;
import com.nivex.settings.Setting;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class NivexClickGui extends Screen {

    private ModuleCategory selectedCategory = ModuleCategory.COMBAT;

    private static final int PANEL_WIDTH = 460;
    private static final int PANEL_HEIGHT = 290;

    public NivexClickGui() {
        super(Component.literal("Nivex Client"));
    }

    @Override
    protected void init() {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        int buttonY = top + 62;

        addCategoryButton("Combat", ModuleCategory.COMBAT, left, buttonY);
        addCategoryButton("Movement", ModuleCategory.MOVEMENT, left, buttonY + 27);
        addCategoryButton("Player", ModuleCategory.PLAYER, left, buttonY + 54);
        addCategoryButton("Visuals", ModuleCategory.VISUALS, left, buttonY + 81);
        addCategoryButton("World", ModuleCategory.WORLD, left, buttonY + 108);
        addCategoryButton("Misc", ModuleCategory.MISC, left, buttonY + 135);
        addCategoryButton("Performance", ModuleCategory.PERFORMANCE, left, buttonY + 162);

        addModuleWidgets(left, top);
    }

    private void addCategoryButton(
            String name,
            ModuleCategory category,
            int x,
            int y
    ) {
        this.addRenderableWidget(
            Button.builder(
                Component.literal(
                    selectedCategory == category ? "> " + name : name
                ),
                button -> {
                    selectedCategory = category;
                    clearWidgets();
                    init();
                }
            )
            .bounds(x + 12, y, 115, 22)
            .build()
        );
    }

    private void addModuleWidgets(int left, int top) {
        var modules = Nivex.MODULE_MANAGER.getModules(selectedCategory);

        int moduleY = top + 105;

        for (Module module : modules) {

            Button moduleButton = Button.builder(
                getModuleLabel(module),
                button -> {
                    module.toggle();
                    button.setMessage(getModuleLabel(module));
                }
            )
            .bounds(left + 153, moduleY, 280, 22)
            .build();

            this.addRenderableWidget(moduleButton);

            moduleY += 30;

            for (Setting<?> setting : module.getSettings()) {
                addSettingWidget(setting, left + 153, moduleY);
                moduleY += 28;
            }
        }
    }

    private Component getModuleLabel(Module module) {
        return Component.literal(
            module.getName() + " [" +
            (module.isEnabled() ? "ON" : "OFF") + "]"
        );
    }

    private void addSettingWidget(
            Setting<?> setting,
            int x,
            int y
    ) {

        if (setting instanceof BooleanSetting booleanSetting) {

            Button button = Button.builder(
                getBooleanLabel(booleanSetting),
                b -> {
                    booleanSetting.toggle();
                    b.setMessage(getBooleanLabel(booleanSetting));
                }
            )
            .bounds(x, y, 280, 22)
            .build();

            this.addRenderableWidget(button);

        } else if (setting instanceof NumberSetting numberSetting) {

            Button decrease = Button.builder(
                Component.literal("-"),
                b -> {
                    numberSetting.setValue(
                        numberSetting.getValue() - numberSetting.getIncrement()
                    );
                }
            )
            .bounds(x + 190, y, 30, 22)
            .build();

            Button increase = Button.builder(
                Component.literal("+"),
                b -> {
                    numberSetting.setValue(
                        numberSetting.getValue() + numberSetting.getIncrement()
                    );
                }
            )
            .bounds(x + 225, y, 30, 22)
            .build();

            this.addRenderableWidget(decrease);
            this.addRenderableWidget(increase);

        } else if (setting instanceof ModeSetting modeSetting) {

            Button button = Button.builder(
                getModeLabel(modeSetting),
                b -> {
                    modeSetting.setNextMode();
                    b.setMessage(getModeLabel(modeSetting));
                }
            )
            .bounds(x, y, 280, 22)
            .build();

            this.addRenderableWidget(button);
        }
    }

    private Component getBooleanLabel(BooleanSetting setting) {
        return Component.literal(
            setting.getName() + " [" +
            (setting.isEnabled() ? "ON" : "OFF") + "]"
        );
    }

    private Component getModeLabel(ModeSetting setting) {
        return Component.literal(
            setting.getName() + ": " + setting.getValue()
        );
    }

    @Override
    public void render(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {

        this.renderBackground(graphics, mouseX, mouseY, partialTick);

        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;
        int right = left + PANEL_WIDTH;
        int bottom = top + PANEL_HEIGHT;

        // Main panel
        graphics.fill(left, top, right, bottom, 0xF0101010);

        // Grayscale gradient header
        graphics.fillGradient(
            left, top, right, top + 3,
            0xFFFFFFFF, 0xFF777777
        );

        // Header
        graphics.drawString(
            this.font,
            "NIVEX CLIENT",
            left + 15,
            top + 16,
            0xFFFFFFFF
        );

        graphics.drawString(
            this.font,
            "1.21.11 | CLIENT MENU",
            left + 15,
            top + 30,
            0xFFAAAAAA
        );

        // Sidebar
        graphics.fill(
            left + 8,
            top + 53,
            left + 133,
            bottom - 10,
            0xFF181818
        );

        // Content panel
        graphics.fill(
            left + 140,
            top + 53,
            right - 10,
            bottom - 10,
            0xFF202020
        );

        graphics.drawString(
            this.font,
            selectedCategory.name(),
            left + 153,
            top + 68,
            0xFFFFFFFF
        );

        graphics.drawString(
            this.font,
            "Registered modules: " +
            Nivex.MODULE_MANAGER.getModules(selectedCategory).size(),
            left + 153,
            top + 83,
            0xFFAAAAAA
        );

        if (Nivex.MODULE_MANAGER.getModules(selectedCategory).isEmpty()) {
            graphics.drawString(
                this.font,
                "No modules in this category yet.",
                left + 153,
                top + 108,
                0xFF888888
            );
        }

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
