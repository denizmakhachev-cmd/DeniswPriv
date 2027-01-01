package com.deniswpriv.mixin;

import com.deniswpriv.CostumeSky;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {

    @Inject(
        method = "renderSky",
        at = @At("TAIL")
    )
    private void deniswpriv$renderCostumeSky(
        MatrixStack matrices,
        Matrix4f projectionMatrix,
        float tickDelta,
        Camera camera,
        boolean thickFog,
        Runnable fogCallback,
        CallbackInfo ci
    ) {
        if (!CostumeSky.enabled) {
            return;
        }
    }
}
