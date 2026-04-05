package com.thehappymcrealm.happyclient.utils;

import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;

public class RenderUtils {

    public static void drawRect(MatrixStack matrices, int x, int y, int width, int height, int color) {
        RenderSystem.enableBlend();
        RenderSystem.disableTexture();
        RenderSystem.defaultBlendFunc();

        BufferBuilder bufferBuilder = Tessellator.getInstance().getBuffer();
        bufferBuilder.begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);

        float alpha = (color >> 24 & 255) / 255.0F;
        float red = (color >> 16 & 255) / 255.0F;
        float green = (color >> 8 & 255) / 255.0F;
        float blue = (color & 255) / 255.0F;

        bufferBuilder.vertex(matrices.peek().getPositionMatrix(), x, y + height, 0).color(red, green, blue, alpha).next();
        bufferBuilder.vertex(matrices.peek().getPositionMatrix(), x + width, y + height, 0).color(red, green, blue, alpha).next();
        bufferBuilder.vertex(matrices.peek().getPositionMatrix(), x + width, y, 0).color(red, green, blue, alpha).next();
        bufferBuilder.vertex(matrices.peek().getPositionMatrix(), x, y, 0).color(red, green, blue, alpha).next();

        bufferBuilder.end();
        Tessellator.getInstance().draw();

        RenderSystem.enableTexture();
        RenderSystem.disableBlend();
    }
}