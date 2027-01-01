
package com.deniswpriv;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class DeniswPrivScreen extends Screen {

    private int selectedCategory = 0;
    private int waitingForKey = -1;

    private final String[] categories = {
        "Combat", "Visual", "Movement",
        "HUD", "Menu", "Configs"
    };

    private final String[][] modules = {
        {"Target", "Aim Assist", "Trigger"},
        {"ESP", "FullBright", "Nametags", "Chams", "Costume Sky"},
        {"Sprint", "Fly", "Speed", "Elytra"},
        {"Watermark", "ArrayList", "Notifications"},
        {"GUI Settings", "Theme", "Colors"},
        {"Save Config", "Load Config"}
    };

    private final boolean[][] enabled = new boolean[6][5];
    private final int[][] keybinds = new int[6][5];

    public DeniswPrivScreen() {
        super(Text.literal("BYPASSER"));
    }

    private boolean isEnabled(int category, int module) {
        if (category == 1 && module == 4) {
            return CostumeSky.enabled;
        }
        return enabled[category][module];
    }

    private void toggleModule(int category, int module) {
        if (category == 1 && module == 4) {
            CostumeSky.enabled = !CostumeSky.enabled;
        } else {
            enabled[category][module] = !enabled[category][module];
        }
    }

    @Override
    public void render(DrawContext context, int mouseX,
                       int mouseY, float delta) {
        this.renderBackground(context);

        int x = (width - 430) / 2;
        int y = (height - 300) / 2;

        context.fill(x, y, x + 430, y + 300, 0xD9090909);
        context.fill(x, y, x + 430, y + 38, 0xCC242424);
        context.fill(x, y + 38, x + 115, y + 300, 0xAA181818);

        context.fill(x, y, x + 430, y + 1, 0x99FFFFFF);
        context.fill(x, y, x + 1, y + 300, 0x66FFFFFF);
        context.fill(x + 429, y, x + 430, y + 300, 0x44FFFFFF);
        context.fill(x, y + 299, x + 430, y + 300, 0x44FFFFFF);

        context.drawText(textRenderer, "BYPASSER",
            x + 14, y + 15, 0xFFFFFFFF, false);
        context.drawText(textRenderer, "1.20.1",
            x + 382, y + 15, 0xFFAAAAAA, false);

        for (int i = 0; i < categories.length; i++) {
            int cy = y + 54 + i * 36;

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
            int my = y + 75 + i * 42;
            boolean active = isEnabled(selectedCategory, i);

            context.fill(x + 128, my,
                x + 414, my + 36, 0x77383838);

            context.drawText(textRenderer, currentModules[i],
                x + 140, my + 5, 0xFFFFFFFF, false);

            context.drawText(textRenderer, active ? "ON" : "OFF",
                x + 140, my + 20,
                active ? 0xFF55FFAA : 0xFF999999, false);

            String keyName = keybinds[selectedCategory][i]
                == GLFW.GLFW_KEY_UNKNOWN
                ? "NONE"
                : InputUtil.fromKeyCode(
                    keybinds[selectedCategory][i], 0
                  ).getLocalizedText().getString();

            context.fill(x + 310, my + 5,
                x + 405, my + 30, 0xAA222222);

            context.drawText(textRenderer,
                waitingForKey == i ? "PRESS KEY" : keyName,
                x + 318, my + 13, 0xFFFFFFFF, false);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX,
                                double mouseY, int button) {
        int x = (width - 430) / 2;
        int y = (height - 300) / 2;

        if (button == 0) {
            for (int i = 0; i < categories.length; i++) {
                int cy = y + 54 + i * 36;

                if (mouseX >= x + 7 && mouseX <= x + 107
                    && mouseY >= cy - 5 && mouseY <= cy + 22) {
                    selectedCategory = i;
                    waitingForKey = -1;
                    return true;
                }
            }

            for (int i = 0; i < modules[selectedCategory].length; i++) {
                int my = y + 75 + i * 42;

                if (mouseX >= x + 128 && mouseX <= x + 405
                    && mouseY >= my && mouseY <= my + 36) {
                    if (mouseX >= x + 300) {
                        waitingForKey = i;
                    } else {
                        toggleModule(selectedCategory, i);
                    }
                    return true;
                }
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (waitingForKey != -1) {
            keybinds[selectedCategory][waitingForKey] = keyCode;
            waitingForKey = -1;
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
