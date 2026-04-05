package com.thehappymcrealm.happyclient.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;

public class CpsElement extends HudElement {

    private int cps = 0; // Placeholder, need to implement click tracking

    public CpsElement() {
        super(10, 30, 50, 20);
    }

    @Override
    public void render(MatrixStack matrixStack, float tickDelta) {
        MinecraftClient client = MinecraftClient.getInstance();
        String text = "CPS: " + cps;
        client.textRenderer.draw(matrixStack, Text.of(text), x, y, 0xFFFFFF);
    }
}