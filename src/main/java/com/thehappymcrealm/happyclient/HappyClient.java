package com.thehappymcrealm.happyclient;

import net.fabricmc.api.ModInitializer;
import com.thehappymcrealm.happyclient.core.ClientCore;

public class HappyClient implements ModInitializer {

    public static final String MOD_ID = "happyclient";
    public static final String MOD_NAME = "Happy Client";
    public static final String VERSION = "0.1 Beta";

    @Override
    public void onInitialize() {
        ClientCore.init();
    }
}