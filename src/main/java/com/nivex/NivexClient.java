
package com.nivex;

import com.nivex.gui.NivexClickGui;
import com.nivex.hud.HudManager;
import com.nivex.hud.HudEditorScreen;
import com.nivex.hud.FpsHudElement;
import com.nivex.hud.CoordinatesHudElement;
import com.nivex.hud.KeystrokesHudElement;
import com.nivex.hud.PingHudElement;
import com.nivex.hud.WatermarkHudElement;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.Lazy;

@Mod(value = Nivex.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = Nivex.MOD_ID, value = Dist.CLIENT)
public class NivexClient {

    public static final HudManager HUD_MANAGER = new HudManager();

    private static final Lazy<KeyMapping> OPEN_GUI =
        Lazy.of(() -> new KeyMapping(
            "key.nivex.open_gui",
            InputConstants.Type.KEYSYM,
            InputConstants.KEY_RSHIFT,
            KeyMapping.Category.MISC
        ));

    private static final Lazy<KeyMapping> OPEN_HUD_EDITOR =
        Lazy.of(() -> new KeyMapping(
            "key.nivex.open_hud_editor",
            InputConstants.Type.KEYSYM,
            InputConstants.KEY_RCONTROL,
            KeyMapping.Category.MISC
        ));

    public NivexClient(IEventBus modEventBus, ModContainer container) {

        container.registerExtensionPoint(
            IConfigScreenFactory.class,
            ConfigurationScreen::new
        );

        HUD_MANAGER.register(new FpsHudElement());
        HUD_MANAGER.register(new CoordinatesHudElement());
        HUD_MANAGER.register(new KeystrokesHudElement());
        HUD_MANAGER.register(new PingHudElement());
        HUD_MANAGER.register(new WatermarkHudElement());

        modEventBus.addListener(NivexClient::registerKeyMappings);

        NeoForge.EVENT_BUS.addListener(NivexClient::onClientTick);
        NeoForge.EVENT_BUS.addListener(NivexClient::onRenderGui);
    }

    private static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_GUI.get());
        event.register(OPEN_HUD_EDITOR.get());
    }

    private static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();

        while (OPEN_GUI.get().consumeClick()) {
            minecraft.setScreen(new NivexClickGui());
        }

        while (OPEN_HUD_EDITOR.get().consumeClick()) {
            minecraft.setScreen(new HudEditorScreen());
        }
    }

    private static void onRenderGui(RenderGuiEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();

        HUD_MANAGER.render(
            event.getGuiGraphics(),
            minecraft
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
