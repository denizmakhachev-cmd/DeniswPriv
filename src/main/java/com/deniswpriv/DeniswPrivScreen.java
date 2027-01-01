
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

    private boolean silentMode = true;

    public DeniswPrivScreen() {
        super(Text.literal("BYPASSER"));
    }

    @Override
    public void render(DrawContext context, int mouseX,
                       int mouseY, float delta) {
        this.renderBackground(context);

        int x = (width - 430) / 2;
        int y = (height - 270) / 2;

        context.fill(x, y, x + 430, y + 270, 0xD9090909);
        context.fill(x, y, x + 430, y + 38, 0xCC242424);
        context.fill(x + 1, y + 1, x + 429, y + 37, 0x55222222);

        context.fill(x, y + 38, x + 115, y + 269, 0xAA181818);
        context.fill(x + 115, y + 38, x + 116, y + 270, 0x55777777);

        context.fill(x, y, x + 430, y + 1, 0x99FFFFFF);
        context.fill(x, y, x + 1, y + 270, 0x66FFFFFF);
        context.fill(x + 429, y, x + 430, y + 270, 0x44FFFFFF);
        context.fill(x, y + 269, x + 430, y + 270, 0x44FFFFFF);

        context.drawText(textRenderer, "BYPASSER",
            x + 14, y + 15, 0xFFFFFFFF, false);

        context.drawText(textRenderer, "1.20.1",
            x + 382, y + 15, 0xFFAAAAAA, false);

        for (int i = 0; i < categories.length; i++) {
            int cy = y + 54 + i * 33;

            if (selectedCategory == i) {
                context.fill(x + 7, cy - 5,
                    x + 107, cy + 22, 0x66555555);
                context.fill(x + 7, cy - 5,
                    x + 9, cy + 22, 0xFFFFFFFF);
            }

            context.drawText(textRenderer, categories[i],
                x + 17, cy + 4,
                selectedCategory == i
                    ? 0xFFFFFFFF : 0xFFAAAAAA, false);
        }

        context.drawText(textRenderer, categories[selectedCategory],
            x + 132, y + 55, 0xFFFFFFFF, false);

        String[] currentModules = modules[selectedCategory];

        for (int i = 0; i < currentModules.length; i++) {
            int my = y + 75 + i * 38;

            context.fill(x + 128, my,
                x + 414, my + 30, 0x77383838);
            context.fill(x + 128, my,
                x + 414, my + 1, 0x55FFFFFF);

            context.drawText(textRenderer, currentModules[i],
                x + 140, my + 11, 0xFFFFFFFF, false);

            context.fill(x + 389, my + 9,
                x + 402, my + 21,
                enabled[selectedCategory][i]
                    ? 0xFFFFFFFF : 0xFF666666);
        }

        if (selectedCategory == 0 && enabled[0][0]) {
            context.fill(x + 128, y + 125,
                x + 414, y + 255, 0xAA171717);

            context.drawText(textRenderer, "TARGET SETTINGS",
                x + 140, y + 135, 0xFFFFFFFF, false);

            context.drawText(textRenderer,
                "Auto Firework: " +
                (AutoFirework.enabled ? "ON" : "OFF"),
                x + 140, y + 160, 0xFFFFFFFF, false);

            context.drawText(textRenderer,
                "Min Delay: " + AutoFirework.minDelay + " ms",
                x + 140, y + 182, 0xFFCCCCCC, false);

            context.drawText(textRenderer,
                "Max Delay: " + AutoFirework.maxDelay + " ms",
                x + 140, y + 204, 0xFFCCCCCC, false);

            context.drawText(textRenderer,
                "Mode: " + (silentMode ? "Silent" : "Normal"),
                x + 140, y + 226, 0xFFCCCCCC, false);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX,
                                double mouseY, int button) {
        int x = (width - 430) / 2;
        int y = (height - 270) / 2;

        if (button == 0) {
            for (int i = 0; i < categories.length; i++) {
                int cy = y + 54 + i * 33;

                if (mouseX >= x + 7 && mouseX <= x + 107
                    && mouseY >= cy - 5 && mouseY <= cy + 22) {
                    selectedCategory = i;
                    return true;
                }
            }

            if (selectedCategory == 0 && enabled[0][0]
                && mouseX >= x + 128 && mouseX <= x + 414) {

                if (mouseY >= y + 153 && mouseY < y + 175) {
                    AutoFirework.enabled = !AutoFirework.enabled;
                    return true;
                }

                if (mouseY >= y + 175 && mouseY < y + 197) {
                    AutoFirework.minDelay =
                        AutoFirework.minDelay >= 1000
                            ? 100 : AutoFirework.minDelay + 100;

                    if (AutoFirework.minDelay > AutoFirework.maxDelay) {
                        AutoFirework.maxDelay = AutoFirework.minDelay;
                    }
                    return true;
                }

                if (mouseY >= y + 197 && mouseY < y + 219) {
                    AutoFirework.maxDelay =
                        AutoFirework.maxDelay >= 1000
                            ? 100 : AutoFirework.maxDelay + 100;

                    if (AutoFirework.maxDelay < AutoFirework.minDelay) {
                        AutoFirework.minDelay = AutoFirework.maxDelay;
                    }
                    return true;
                }

                if (mouseY >= y + 219 && mouseY < y + 241) {
                    silentMode = !silentMode;
                    return true;
                }
            }

            for (int i = 0; i < modules[selectedCategory].length; i++) {
                int my = y + 75 + i * 38;

                if (mouseX >= x + 128 && mouseX <= x + 414
                    && mouseY >= my && mouseY <= my + 30) {
                    enabled[selectedCategory][i] =
                        !enabled[selectedCategory][i];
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
