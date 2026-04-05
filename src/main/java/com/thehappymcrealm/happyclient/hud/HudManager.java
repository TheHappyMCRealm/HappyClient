package com.thehappymcrealm.happyclient.hud;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import java.util.ArrayList;
import java.util.List;

public class HudManager {

    private static final List<HudElement> elements = new ArrayList<>();
    private static boolean editorMode = false;

    public static void init() {
        HudRenderCallback.EVENT.register((matrixStack, tickDelta) -> {
            if (MinecraftClient.getInstance().currentScreen == null) {
                for (HudElement element : elements) {
                    if (element.isEnabled()) {
                        element.render(matrixStack, tickDelta);
                    }
                }
                if (editorMode) {
                    renderEditor(matrixStack);
                }
            }
        });

        // Register default elements
        elements.add(new FpsElement());
        elements.add(new CpsElement());
        elements.add(new CoordinatesElement());
        elements.add(new PingElement());
        elements.add(new DirectionElement());
    }

    public static List<HudElement> getElements() {
        return elements;
    }

    public static boolean isEditorMode() {
        return editorMode;
    }

    public static void setEditorMode(boolean editorMode) {
        HudManager.editorMode = editorMode;
    }

    private static void renderEditor(MatrixStack matrixStack) {
        // Render outlines for elements
        for (HudElement element : elements) {
            if (element.isEnabled()) {
                element.renderOutline(matrixStack);
            }
        }
    }
}