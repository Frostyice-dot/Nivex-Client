package com.nivex;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

import com.nivex.modules.ModuleManager;
import com.nivex.modules.TestModule;
import com.nivex.modules.StorageEspModule;
import com.nivex.modules.BlockEspModule;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(Nivex.MOD_ID)
public class Nivex {

    public static final String MOD_ID = "nivex";
    public static final String MOD_NAME = "Nivex Client";

    public static final Logger LOGGER = LogUtils.getLogger();

    public static final ModuleManager MODULE_MANAGER = new ModuleManager();

    public Nivex(IEventBus modEventBus, ModContainer modContainer) {

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        MODULE_MANAGER.register(new TestModule());
        MODULE_MANAGER.register(new StorageEspModule());
        MODULE_MANAGER.register(new BlockEspModule());

        LOGGER.info("Nivex Client initialized!");
        LOGGER.info("Registered modules: {}", MODULE_MANAGER.getModules().size());

        LOGGER.info("Test Module registered: {}",
                MODULE_MANAGER.isRegistered("Test Module"));

        LOGGER.info("Storage ESP registered: {}",
                MODULE_MANAGER.isRegistered("Storage ESP"));

        LOGGER.info("Block ESP registered: {}",
                MODULE_MANAGER.isRegistered("Block ESP"));
    }
}