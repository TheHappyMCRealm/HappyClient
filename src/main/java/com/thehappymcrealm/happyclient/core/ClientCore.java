package com.thehappymcrealm.happyclient.core;

import com.thehappymcrealm.happyclient.modules.ModuleManager;
import com.thehappymcrealm.happyclient.hud.HudManager;
import com.thehappymcrealm.happyclient.gui.ClickGui;
import com.thehappymcrealm.happyclient.cosmetics.CosmeticManager;
import com.thehappymcrealm.happyclient.settings.SettingManager;
import com.thehappymcrealm.happyclient.utils.ConfigUtils;

public class ClientCore {

    public static void init() {
        SettingManager.init();
        ModuleManager.init();
        HudManager.init();
        CosmeticManager.init();
        ClickGui.init();
        ConfigUtils.loadConfig();
    }

    public static void shutdown() {
        ConfigUtils.saveConfig();
    }
}