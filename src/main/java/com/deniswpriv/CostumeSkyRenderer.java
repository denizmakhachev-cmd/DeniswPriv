package com.deniswpriv;

import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.math.MatrixStack;

import com.mojang.blaze3d.systems.RenderSystem;

import org.joml.Matrix4f;

public class CostumeSkyRenderer {

    public static final Identifier SKY_TEXTURE =
        new Identifier("deniswpriv", "textures/sky/sky.png");

    public static void render(MatrixStack matrices) {
        if (!CostumeSky.enabled) {
            return;
        }

        RenderSystem.setShader(GameRenderer::getPositionTexProgram);
        RenderSystem.setShaderTexture(0, SKY_TEXTURE);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);

        Matrix4f matrix = matrices.peek().getPositionMatrix();

        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();

        buffer.begin(
            VertexFormat.DrawMode.QUADS,
            VertexFormats.POSITION_TEXTURE
        );

        float s = 100.0F;

        face(buffer, matrix,
            -s, -s, -s, s, -s, -s,
            s, s, -s, -s, s, -s);

        face(buffer, matrix,
            s, -s, s, -s, -s, s,
            -s, s, s, s, s, s);

        face(buffer, matrix,
            -s, -s, s, -s, -s, -s,
            -s, s, -s, -s, s, s);

        face(buffer, matrix,
            s, -s, -s, s, -s, s,
            s, s, s, s, s, -s);

        face(buffer, matrix,
            -s, s, -s, s, s, -s,
            s, s, s, -s, s, s);

        face(buffer, matrix,
            -s, -s, s, s, -s, s,
            s, -s, -s, -s, -s, -s);

        BufferRenderer.drawWithGlobalProgram(buffer.end());

        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private static void face(
        BufferBuilder buffer,
        Matrix4f matrix,
        float x1, float y1, float z1,
        float x2, float y2, float z2,
        float x3, float y3, float z3,
        float x4, float y4, float z4
    ) {
        buffer.vertex(matrix, x1, y1, z1).texture(0, 1).next();
        buffer.vertex(matrix, x2, y2, z2).texture(1, 1).next();
        buffer.vertex(matrix, x3, y3, z3).texture(1, 0).next();
        buffer.vertex(matrix, x4, y4, z4).texture(0, 0).next();
    }

    private CostumeSkyRenderer() {
    }
}
