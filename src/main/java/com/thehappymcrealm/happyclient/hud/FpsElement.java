package com.thehappymcrealm.happyclient.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;

public class FpsElement extends HudElement {

    public FpsElement() {
        super(10, 10, 50, 20);
    }

    @Override
    public void render(MatrixStack matrixStack, float tickDelta) {
        MinecraftClient client = MinecraftClient.getInstance();
        int fps = client.getCurrentFps();
        String text = "FPS: " + fps;
        client.textRenderer.draw(matrixStack, Text.of(text), x, y, 0xFFFFFF);
    }
}