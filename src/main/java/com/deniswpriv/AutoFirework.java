
package com.deniswpriv;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class AutoFirework {

    public static boolean enabled = true;
    public static int minDelay = 100;
    public static int maxDelay = 1000;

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

        for (int i = 0; i < 9; i++) {
            if (client.player.getInventory()
                    .getStack(i).isOf(Items.FIREWORK_ROCKET)) {

                int oldSlot = client.player.getInventory().selectedSlot;
                client.player.getInventory().selectedSlot = i;

                client.interactionManager.interactItem(
                    client.player, Hand.MAIN_HAND
                );

                client.player.getInventory().selectedSlot = oldSlot;

                int min = Math.max(1, minDelay);
                int max = Math.max(min, maxDelay);
                int delay = min + (int) (Math.random() * (max - min + 1));

                nextUseTime = now + delay;
                break;
            }
        }
    }
}
