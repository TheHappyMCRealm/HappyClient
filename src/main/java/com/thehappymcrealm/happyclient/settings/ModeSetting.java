package com.thehappymcrealm.happyclient.settings;

import java.util.List;

public class ModeSetting extends Setting<String> {

    private final List<String> modes;

    public ModeSetting(String key, String name, String defaultValue, List<String> modes) {
        super(key, name, defaultValue);
        this.modes = modes;
    }

    public List<String> getModes() {
        return modes;
    }

    @Override
    public void reset() {
        value = defaultValue;
    }
}