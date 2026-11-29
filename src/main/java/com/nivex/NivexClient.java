
package com.nivex;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = Nivex.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = Nivex.MOD_ID, value = Dist.CLIENT)
public class NivexClient {

    public NivexClient(ModContainer container) {
        container.registerExtensionPoint(
            IConfigScreenFactory.class,
            ConfigurationScreen::new
        );
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        Nivex.LOGGER.info("Nivex Client setup complete!");
        Nivex.LOGGER.info(
            "Minecraft username: {}",
            Minecraft.getInstance().getUser().getName()
        );
    }
}
