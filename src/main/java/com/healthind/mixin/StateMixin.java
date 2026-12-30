package com.healthind.mixin;

import com.healthind.HealthData;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(AvatarRenderState.class)
public abstract class StateMixin implements HealthData {
    @Unique private float hi$health, hi$max, hi$tagY;
    @Unique private boolean hi$self;

    @Override public void hi$set(float health, float maxHealth, float tagY, boolean self) {
        hi$health = health; hi$max = maxHealth; hi$tagY = tagY; hi$self = self;
    }
    @Override public float hi$health() { return hi$health; }
    @Override public float hi$max() { return hi$max; }
    @Override public float hi$tagY() { return hi$tagY; }
    @Override public boolean hi$self() { return hi$self; }
}
