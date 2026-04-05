package com.thehappymcrealm.happyclient.cosmetics;

public abstract class Cosmetic {

    private final String name;
    private boolean enabled;

    public Cosmetic(String name) {
        this.name = name;
        this.enabled = false;
    }

    public String getName() {
        return name;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public abstract void render(); // Or specific render method
}