package com.deniswpriv;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class DeniswPrivScreen extends Screen {

    public DeniswPrivScreen() {
        super(Text.literal("DeniswPriv"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context);

        int x = (this.width - 420) / 2;
        int y = (this.height - 260) / 2;

        context.fill(x, y, x + 420, y + 260, 0xE8101420);
        context.fill(x, y, x + 420, y + 35, 0xFF202B40);

        context.drawText(
            this.textRenderer,
            "DeniswPriv",
            x + 15,
            y + 13,
            0xFF55AAFF,
            false
        );

        context.drawText(this.textRenderer, "Combat", x + 20, y + 65, 0xFFFFFFFF, false);
        context.drawText(this.textRenderer, "Movement", x + 20, y + 95, 0xFFFFFFFF, false);
        context.drawText(this.textRenderer, "Visual", x + 20, y + 125, 0xFFFFFFFF, false);
        context.drawText(this.textRenderer, "HUD", x + 20, y + 155, 0xFFFFFFFF, false);
        context.drawText(this.textRenderer, "Configs", x + 20, y + 185, 0xFFFFFFFF, false);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
