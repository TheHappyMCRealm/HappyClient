package com.thehappymcrealm.happyclient.cosmetics;

import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import java.util.ArrayList;
import java.util.List;

public class CosmeticManager {

    private static final List<Cosmetic> cosmetics = new ArrayList<>();

    public static void init() {
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((entityType, entityRenderer, registrationHelper, context) -> {
            if (entityRenderer instanceof PlayerEntityRenderer) {
                // Register cosmetic renderers
                for (Cosmetic cosmetic : cosmetics) {
                    if (cosmetic.isEnabled()) {
                        registrationHelper.register(new CosmeticFeatureRenderer<>((PlayerEntityRenderer) entityRenderer, cosmetic));
                    }
                }
            }
        });

        // Register default cosmetics
        cosmetics.add(new CapeCosmetic());
    }

    public static List<Cosmetic> getCosmetics() {
        return cosmetics;
    }
}