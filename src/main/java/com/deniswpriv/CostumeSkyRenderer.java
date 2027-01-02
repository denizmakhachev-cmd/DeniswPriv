
package com.deniswpriv;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;

public class CostumeSkyRenderer {

    private static final Identifier SKY_TEXTURE =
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

        int longitudeSteps = 64;
        int latitudeSteps = 32;
        float radius = 100.0F;

        buffer.begin(
            VertexFormat.DrawMode.QUADS,
            VertexFormats.POSITION_TEXTURE
        );

        for (int y = 0; y < latitudeSteps; y++) {
            float v1 = (float) y / latitudeSteps;
            float v2 = (float) (y + 1) / latitudeSteps;

            float lat1 = (float) (Math.PI * (0.5 - v1));
            float lat2 = (float) (Math.PI * (0.5 - v2));

            for (int x = 0; x < longitudeSteps; x++) {
                float u1 = (float) x / longitudeSteps;
                float u2 = (float) (x + 1) / longitudeSteps;

                float lon1 = (float) (u1 * Math.PI * 2.0);
                float lon2 = (float) (u2 * Math.PI * 2.0);

                vertex(buffer, matrix, radius, lat1, lon1, u1, v1);
                vertex(buffer, matrix, radius, lat1, lon2, u2, v1);
                vertex(buffer, matrix, radius, lat2, lon2, u2, v2);
                vertex(buffer, matrix, radius, lat2, lon1, u1, v2);
            }
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());

        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private static void vertex(
        BufferBuilder buffer,
        Matrix4f matrix,
        float radius,
        float latitude,
        float longitude,
        float u,
        float v
    ) {
        float x = -radius * (float) Math.cos(latitude)
            * (float) Math.sin(longitude);

        float y = radius * (float) Math.sin(latitude);

        float z = radius * (float) Math.cos(latitude)
            * (float) Math.cos(longitude);

        buffer.vertex(matrix, x, y, z)
            .texture(u, v)
            .next();
    }

    private CostumeSkyRenderer() {
    }
}
