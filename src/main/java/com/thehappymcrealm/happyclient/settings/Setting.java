package com.thehappymcrealm.happyclient.settings;

public abstract class Setting<T> {

    protected final String key;
    protected final String name;
    protected T value;
    protected final T defaultValue;

    public Setting(String key, String name, T defaultValue) {
        this.key = key;
        this.name = name;
        this.value = defaultValue;
        this.defaultValue = defaultValue;
    }

    public String getKey() {
        return key;
    }

    public String getName() {
        return name;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public T getDefaultValue() {
        return defaultValue;
    }

    public abstract void reset();
}