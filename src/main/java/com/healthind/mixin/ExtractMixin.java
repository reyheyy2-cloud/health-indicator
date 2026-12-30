package com.healthind.mixin;

import com.healthind.HealthData;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityAttachment;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public abstract class ExtractMixin {
    @Inject(method = "extractRenderState", at = @At("RETURN"))
    private void hi$extract(Entity entity, EntityRenderState state, float partialTicks, CallbackInfo ci) {
        if (state instanceof HealthData data && entity instanceof Avatar avatar) {
            Vec3 tag = avatar.getAttachments().getNullable(EntityAttachment.NAME_TAG, 0, avatar.getYRot(partialTicks));
            float y = tag == null ? avatar.getBbHeight() : (float) tag.y;
            data.hi$set(avatar.getHealth() + avatar.getAbsorptionAmount(), avatar.getMaxHealth(), y,
                    avatar == Minecraft.getInstance().player);
        }
    }
}
