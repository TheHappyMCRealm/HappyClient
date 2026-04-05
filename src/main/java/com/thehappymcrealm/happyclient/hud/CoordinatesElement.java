package com.thehappymcrealm.happyclient.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public class CoordinatesElement extends HudElement {

    public CoordinatesElement() {
        super(10, 50, 100, 20);
    }

    @Override
    public void render(MatrixStack matrixStack, float tickDelta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            BlockPos pos = client.player.getBlockPos();
            String text = String.format("XYZ: %d %d %d", pos.getX(), pos.getY(), pos.getZ());
            client.textRenderer.draw(matrixStack, Text.of(text), x, y, 0xFFFFFF);
        }
    }
}