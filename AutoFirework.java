package com.deniswpriv;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class AutoFirework {

    public static boolean enabled = false;

    private static long nextUseTime = 0;

    public static void tick(MinecraftClient client) {
        if (!enabled || client.player == null
                || client.interactionManager == null) {
            return;
        }

        if (!client.player.isFallFlying()) {
            return;
        }

        long now = System.currentTimeMillis();

        if (now < nextUseTime) {
            return;
        }

        int slot = -1;

        for (int i = 0; i < 9; i++) {
            if (client.player.getInventory()
                    .getStack(i).isOf(Items.FIREWORK_ROCKET)) {
                slot = i;
                break;
            }
        }

        if (slot == -1) {
            return;
        }

        int oldSlot = client.player.getInventory().selectedSlot;

        client.player.getInventory().selectedSlot = slot;

        client.interactionManager.interactItem(
            client.player, Hand.MAIN_HAND
        );

        client.player.getInventory().selectedSlot = oldSlot;

        nextUseTime = now + 1000;
    }
}
