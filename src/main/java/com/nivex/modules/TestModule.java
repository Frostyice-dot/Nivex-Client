package com.nivex.modules;

import com.nivex.Nivex;

public class TestModule extends Module {

    public TestModule() {
        super(
            "Test Module",
            "Checks that the Nivex module system works",
            ModuleCategory.MISC
        );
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
