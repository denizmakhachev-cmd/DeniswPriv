package com.deniswpriv;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;

public class CostumeSkyRenderer {

    public static final Identifier SKY_TEXTURE =
        new Identifier("deniswpriv", "textures/sky/sky.png");

    public static boolean isActive() {
        MinecraftClient client = MinecraftClient.getInstance();

        return CostumeSky.enabled
            && client.world != null
            && client.player != null;
    }

    private CostumeSkyRenderer() {
    }
}
