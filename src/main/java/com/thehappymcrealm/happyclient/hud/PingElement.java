package com.thehappymcrealm.happyclient.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;

public class PingElement extends HudElement {

    public PingElement() {
        super(10, 70, 50, 20);
    }

    @Override
    public void render(MatrixStack matrixStack, float tickDelta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getNetworkHandler() != null) {
            int ping = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid()).getLatency();
            String text = "Ping: " + ping + "ms";
            client.textRenderer.draw(matrixStack, Text.of(text), x, y, 0xFFFFFF);
        }
    }
}