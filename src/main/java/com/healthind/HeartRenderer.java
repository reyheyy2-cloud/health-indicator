package com.healthind;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;

public final class HeartRenderer {
    private static TextureAtlasSprite sprite(String name) {
        return Minecraft.getInstance().getAtlasManager()
                .get(new SpriteId(Sheets.GUI_SHEET, Identifier.withDefaultNamespace("hud/heart/" + name)));
    }

    // Invisible players are drawn too, on purpose. Walls still hide the hearts.
    public static void render(AvatarRenderState state, PoseStack pose, SubmitNodeCollector collector,
            CameraRenderState camera) {
        HealthData data = (HealthData) (Object) state;
        if (data.hi$self() || state.isSpectator || state.distanceToCameraSq > 64 * 64) return;

        int hp = (int) Math.ceil(data.hi$health());
        int slots = (int) Math.ceil(Math.max(data.hi$max(), data.hi$health()) / 2.0);
        TextureAtlasSprite empty = sprite("container"), full = sprite("full"), half = sprite("half");

        pose.pushPose();
        pose.translate(0.0F, data.hi$tagY() + 0.85F, 0.0F);
        pose.rotateAround(camera.orientation, 0.0F, 0.0F, 0.0F);
        pose.scale(0.025F, -0.025F, 0.025F);
        int light = state.lightCoords;
        collector.submitCustomGeometry(pose, RenderTypes.text(full.atlasLocation()), (p, v) -> {
            for (int i = 0; i < slots; i++) {
                int inRow = Math.min(10, slots - i / 10 * 10);
                float x = -(inRow * 8 + 1) / 2.0F + (i % 10) * 8;
                float y = -(i / 10) * 10;
                quad(p, v, empty, x, y, 0.0F, light);
                if (hp >= i * 2 + 2) quad(p, v, full, x, y, 0.1F, light);
                else if (hp == i * 2 + 1) quad(p, v, half, x, y, 0.1F, light);
            }
        });
        pose.popPose();
    }

    private static void quad(PoseStack.Pose p, VertexConsumer v, TextureAtlasSprite s,
            float x, float y, float z, int light) {
        vertex(p, v, x, y, z, s.getU0(), s.getV0(), light);
        vertex(p, v, x, y + 9, z, s.getU0(), s.getV1(), light);
        vertex(p, v, x + 9, y + 9, z, s.getU1(), s.getV1(), light);
        vertex(p, v, x + 9, y, z, s.getU1(), s.getV0(), light);
    }

    private static void vertex(PoseStack.Pose p, VertexConsumer v, float x, float y, float z,
            float u, float w, int light) {
        v.addVertex(p, x, y, z).setUv(u, w).setLight(light).setColor(255, 255, 255, 255);
    }
}
