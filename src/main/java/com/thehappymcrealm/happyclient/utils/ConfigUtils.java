package com.thehappymcrealm.happyclient.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.thehappymcrealm.happyclient.settings.SettingManager;
import net.fabricmc.loader.api.FabricLoader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ConfigUtils {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "happyclient.json");

    public static void loadConfig() {
        if (!CONFIG_FILE.exists()) return;
        try (FileReader reader = new FileReader(CONFIG_FILE)) {
            Map<String, Object> config = GSON.fromJson(reader, Map.class);
            if (config != null) {
                for (Map.Entry<String, Object> entry : config.entrySet()) {
                    // Load settings
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveConfig() {
        Map<String, Object> config = new HashMap<>();
        // Save settings
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(config, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}