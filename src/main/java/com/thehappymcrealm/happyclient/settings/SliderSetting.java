package com.thehappymcrealm.happyclient.settings;

public class SliderSetting extends Setting<Double> {

    private final double min;
    private final double max;

    public SliderSetting(String key, String name, double defaultValue, double min, double max) {
        super(key, name, defaultValue);
        this.min = min;
        this.max = max;
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }

    @Override
    public void reset() {
        value = defaultValue;
    }
}