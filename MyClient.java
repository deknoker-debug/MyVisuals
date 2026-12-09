package com.example.myclient;

import com.example.myclient.gui.ClickGUIScreen;
import com.example.myclient.hud.HudManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

public class MyClient implements ClientModInitializer {
    public static HudManager hud = new HudManager();

    @Override
    public void onInitializeClient() {
        // Открытие ClickGUI по Right Shift
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (client.options.chatKey.wasPressed()) {}

            if (GLFW.glfwGetKey(client.getWindow().getHandle(), GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS
                    && client.currentScreen == null) {
                client.setScreen(new ClickGUIScreen());
            }
        });

        // Рендер HUD
        HudRenderCallback.EVENT.register((context, tickDelta) -> hud.render(context));
    }
}
