package com.healthind;

public interface HealthData {
    void hi$set(float health, float maxHealth, float tagY, boolean self);
    float hi$health();
    float hi$max();
    float hi$tagY();
    boolean hi$self();
}
