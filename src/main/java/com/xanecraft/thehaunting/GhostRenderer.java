
package com.xanecraft.thehaunting;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class GhostRenderer
        extends EntityRenderer<GhostEntity, EntityRenderState> {

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(
                    TheHaunting.MOD_ID,
                    "textures/entity/ghost.png"
            );

    public GhostRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public EntityRenderState createRenderState() {
        return new EntityRenderState();
    }

    @Override
    public void render(
            EntityRenderState state,
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight
    ) {
        poseStack.pushPose();

        poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());

        poseStack.scale(1.5F, 1.5F, 1.0F);

        VertexConsumer vertex = buffer.getBuffer(
                net.minecraft.client.renderer.RenderType.entityTranslucent(TEXTURE)
        );

        PoseStack.Pose pose = poseStack.last();

        float left = -0.5F;
        float right = 0.5F;
        float top = 1.0F;
        float bottom = 0.0F;

        vertex.addVertex(pose, left, bottom, 0)
                .setColor(255, 255, 255, 255)
                .setUv(0, 1)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(packedLight)
                .setNormal(pose, 0, 0, 1);

        vertex.addVertex(pose, right, bottom, 0)
                .setColor(255, 255, 255, 255)
                .setUv(1, 1)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(packedLight)
                .setNormal(pose, 0, 0, 1);

        vertex.addVertex(pose, right, top, 0)
                .setColor(255, 255, 255, 255)
                .setUv(1, 0)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(packedLight)
                .setNormal(pose, 0, 0, 1);

        vertex.addVertex(pose, left, top, 0)
                .setColor(255, 255, 255, 255)
                .setUv(0, 0)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(packedLight)
                .setNormal(pose, 0, 0, 1);

        poseStack.popPose();

        super.render(state, poseStack, buffer, packedLight);
    }
}
