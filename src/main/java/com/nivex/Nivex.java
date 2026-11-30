
package com.nivex;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

import com.nivex.modules.ModuleManager;
import com.nivex.modules.TestModule;
import com.nivex.modules.StorageEspModule;
import com.nivex.modules.BlockEspModule;
import com.nivex.modules.PlayerEspModule;
import com.nivex.modules.MobEspModule;
import com.nivex.modules.CustomCrosshairModule;
import com.nivex.modules.NameTagsModule;
import com.nivex.modules.TracersModule;
import com.nivex.modules.FullbrightModule;
import com.nivex.modules.ItemPhysicsModule;
import com.nivex.modules.NoRenderModule;
import com.nivex.modules.CustomSkyModule;
import com.nivex.modules.FogModule;
import com.nivex.modules.ChamsModule;
import com.nivex.modules.TrailEffectsModule;
import com.nivex.modules.ParticlesModule;
import com.nivex.modules.NoParticlesModule;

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
        MODULE_MANAGER.register(new PlayerEspModule());
        MODULE_MANAGER.register(new MobEspModule());
        MODULE_MANAGER.register(new CustomCrosshairModule());
        MODULE_MANAGER.register(new NameTagsModule());
        MODULE_MANAGER.register(new TracersModule());
        MODULE_MANAGER.register(new FullbrightModule());
        MODULE_MANAGER.register(new ItemPhysicsModule());
        MODULE_MANAGER.register(new NoRenderModule());
        MODULE_MANAGER.register(new CustomSkyModule());
        MODULE_MANAGER.register(new FogModule());
        MODULE_MANAGER.register(new ChamsModule());
        MODULE_MANAGER.register(new TrailEffectsModule());
        MODULE_MANAGER.register(new ParticlesModule());
        MODULE_MANAGER.register(new NoParticlesModule());

        LOGGER.info("Nivex Client initialized!");
        LOGGER.info("Registered modules: {}", MODULE_MANAGER.getModules().size());
    }
}
