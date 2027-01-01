package com.deniswpriv;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class DeniswPriv implements ClientModInitializer {

    private static KeyBinding openGui;
    private static KeyBinding autoFireworkKey;

    @Override
    public void onInitializeClient() {
        openGui = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.deniswpriv.gui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_F6,
            "category.deniswpriv"
        ));

        autoFireworkKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.deniswpriv.autofirework",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_G,
            "category.deniswpriv"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            AutoFirework.tick(client);

            while (openGui.wasPressed()) {
                client.setScreen(new DeniswPrivScreen());
            }

            while (autoFireworkKey.wasPressed()) {
                AutoFirework.enabled = !AutoFirework.enabled;
            }
        });
    }
}
