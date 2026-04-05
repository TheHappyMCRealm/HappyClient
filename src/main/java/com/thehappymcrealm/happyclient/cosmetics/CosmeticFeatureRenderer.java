package com.thehappymcrealm.happyclient.cosmetics;

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;

public class CosmeticFeatureRenderer<T extends LivingEntity, M extends EntityModel<T>> extends FeatureRenderer<T, M> {

    private final Cosmetic cosmetic;

    public CosmeticFeatureRenderer(FeatureRendererContext<T, M> context, Cosmetic cosmetic) {
        super(context);
        this.cosmetic = cosmetic;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, T entity, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
        if (cosmetic.isEnabled()) {
            cosmetic.render();
        }
    }
}