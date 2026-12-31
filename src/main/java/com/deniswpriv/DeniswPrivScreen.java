
package com.deniswpriv;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class DeniswPrivScreen extends Screen {

    private int selectedCategory = 0;

    private final String[] categories = {
        "Combat", "Visual", "Movement",
        "HUD", "Menu", "Configs"
    };

    private final String[][] modules = {
        {"Target"},
        {"ESP", "FullBright", "Nametags", "Chams"},
        {"Sprint", "Fly", "Speed", "Elytra"},
        {"Watermark", "ArrayList", "Notifications"},
        {"GUI Settings", "Theme", "Colors"},
        {"Save Config", "Load Config"}
    };

    private final boolean[][] enabled = new boolean[6][4];

    private boolean autoFirework = true;
    private int minDelay = 100;
    private int maxDelay = 1000;
    private boolean silentMode = true;

    public DeniswPrivScreen() {
        super(Text.literal("DeniswPriv"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context);

        int x = (width - 520) / 2;
        int y = (height - 320) / 2;

        context.fill(x, y, x + 520, y + 320, 0xE9101420);
        context.fill(x, y, x + 520, y + 38, 0xFF171F30);
        context.fill(x, y + 38, x + 145, y + 320, 0xFF111722);

        context.drawText(textRenderer, "DeniswPriv",
            x + 15, y + 14, 0xFF55AAFF, false);

        context.drawText(textRenderer, "1.20.1",
            x + 465, y + 14, 0xFF888888, false);

        for (int i = 0; i < categories.length; i++) {
            int cy = y + 55 + i * 36;

            if (selectedCategory == i) {
                context.fill(x + 8, cy - 5, x + 137, cy + 23, 0xFF263C5A);
                context.fill(x + 8, cy - 5, x + 11, cy + 23, 0xFF55AAFF);
            }

            context.drawText(textRenderer, categories[i],
                x + 20, cy + 4,
                selectedCategory == i ? 0xFF55AAFF : 0xFFCCCCCC, false);
        }

        context.drawText(textRenderer, categories[selectedCategory],
            x + 165, y + 55, 0xFF55AAFF, false);

        String[] currentModules = modules[selectedCategory];

        for (int i = 0; i < currentModules.length; i++) {
            int my = y + 85 + i * 43;

            context.fill(x + 160, my, x + 505, my + 34, 0xFF1C2635);

            context.drawText(textRenderer, currentModules[i],
                x + 175, my + 12, 0xFFFFFFFF, false);

            int color = enabled[selectedCategory][i]
                ? 0xFF55AAFF : 0xFF555D69;

            context.fill(x + 470, my + 10, x + 492, my + 24, color);
        }

        if (selectedCategory == 0 && enabled[0][0]) {
            context.drawText(textRenderer, "Target Settings",
                x + 165, y + 250, 0xFF55AAFF, false);

            context.drawText(textRenderer,
                "Auto Firework: " + (autoFirework ? "ON" : "OFF"),
                x + 165, y + 265, 0xFFFFFFFF, false);

            context.drawText(textRenderer,
                "Min Delay: " + minDelay + " ms",
                x + 165, y + 280, 0xFFFFFFFF, false);

            context.drawText(textRenderer,
                "Max Delay: " + maxDelay + " ms",
                x + 165, y + 295, 0xFFFFFFFF, false);

            context.drawText(textRenderer,
                "Mode: " + (silentMode ? "Silent" : "Normal"),
                x + 165, y + 310, 0xFFFFFFFF, false);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int x = (width - 520) / 2;
        int y = (height - 320) / 2;

        if (button == 0) {
            for (int i = 0; i < categories.length; i++) {
                int cy = y + 55 + i * 36;

                if (mouseX >= x + 8 && mouseX <= x + 137
                    && mouseY >= cy - 5 && mouseY <= cy + 23) {
                    selectedCategory = i;
                    return true;
                }
            }

            for (int i = 0; i < modules[selectedCategory].length; i++) {
                int my = y + 85 + i * 43;

                if (mouseX >= x + 160 && mouseX <= x + 505
                    && mouseY >= my && mouseY <= my + 34) {
                    enabled[selectedCategory][i] =
                        !enabled[selectedCategory][i];
                    return true;
                }
            }

            if (selectedCategory == 0 && enabled[0][0]
                && mouseX >= x + 160 && mouseX <= x + 505) {

                if (mouseY >= y + 260 && mouseY < y + 277) {
                    autoFirework = !autoFirework;
                    return true;
                }

                if (mouseY >= y + 277 && mouseY < y + 292) {
                    minDelay = minDelay >= 1000 ? 100 : minDelay + 100;
                    if (minDelay > maxDelay) maxDelay = minDelay;
                    return true;
                }

                if (mouseY >= y + 292 && mouseY < y + 307) {
                    maxDelay = maxDelay >= 1000 ? 100 : maxDelay + 100;
                    if (maxDelay < minDelay) minDelay = maxDelay;
                    return true;
                }

                if (mouseY >= y + 307 && mouseY <= y + 320) {
                    silentMode = !silentMode;
                    return true;
                }
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
