package com.thehappymcrealm.happyclient.settings;

public class BooleanSetting extends Setting<Boolean> {

    public BooleanSetting(String key, String name, boolean defaultValue) {
        super(key, name, defaultValue);
    }

    @Override
    public void reset() {
        value = defaultValue;
    }
}