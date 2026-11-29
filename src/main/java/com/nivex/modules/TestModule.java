
package com.nivex.modules;

import com.nivex.Nivex;
import com.nivex.settings.BooleanSetting;
import com.nivex.settings.NumberSetting;
import com.nivex.settings.ModeSetting;

import java.util.List;

public class TestModule extends Module {

    public final BooleanSetting particles = new BooleanSetting(
        "Particles",
        "Enable particle effects",
        true
    );

    public final NumberSetting opacity = new NumberSetting(
        "Opacity",
        "Adjust interface opacity",
        80.0,
        0.0,
        100.0,
        5.0
    );

    public final ModeSetting displayMode = new ModeSetting(
        "Display Mode",
        "Choose a display mode",
        "Compact",
        List.of("Compact", "Detailed", "Minimal")
    );

    public TestModule() {
        super(
            "Test Module",
            "Tests the Nivex settings system",
            ModuleCategory.MISC
        );

        addSetting(particles);
        addSetting(opacity);
        addSetting(displayMode);
    }

    @Override
    protected void onEnable() {
        Nivex.LOGGER.info("Test Module enabled!");
    }

    @Override
    protected void onDisable() {
        Nivex.LOGGER.info("Test Module disabled!");
    }
}
