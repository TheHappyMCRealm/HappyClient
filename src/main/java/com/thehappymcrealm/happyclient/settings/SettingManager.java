package com.thehappymcrealm.happyclient.settings;

import java.util.HashMap;
import java.util.Map;

public class SettingManager {

    private static final Map<String, Setting<?>> settings = new HashMap<>();

    public static void init() {
        // Register settings
        // Example: addSetting(new BooleanSetting("fps_boost", "FPS Boost", true));
    }

    public static void addSetting(Setting<?> setting) {
        settings.put(setting.getKey(), setting);
    }

    public static Setting<?> getSetting(String key) {
        return settings.get(key);
    }

    public static Map<String, Setting<?>> getSettings() {
        return settings;
    }
}