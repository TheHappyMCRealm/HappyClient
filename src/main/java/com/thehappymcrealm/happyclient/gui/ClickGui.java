package com.thehappymcrealm.happyclient.gui;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ClickGui {

    private static KeyBinding openGuiKey;

    public static void init() {
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.happyclient.clickgui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RSHIFT,
            "category.happyclient"
        ));

        // Register tick event to check key
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openGuiKey.wasPressed()) {
                client.setScreen(new ClickGuiScreen());
            }
        });
    }
}