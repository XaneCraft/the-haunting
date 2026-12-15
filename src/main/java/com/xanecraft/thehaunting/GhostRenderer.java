
package com.xanecraft.thehaunting;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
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
    public void submit(
            EntityRenderState state,
            PoseStack poseStack,
            SubmitNodeCollector collector,
            CameraRenderState camera
    ) {
        poseStack.pushPose();

        // Face the camera.
        poseStack.mulPose(camera.orientation);

        collector.submitCustomGeometry(
                poseStack,
                RenderTypes.entityTranslucent(TEXTURE),
                (pose, buffer) -> {
                    float width = 0.8F;
                    float height = 1.6F;

                    buffer.addVertex(pose, -width / 2, 0, 0)
                            .setColor(255, 255, 255, 255)
                            .setUv(0, 1)
                            .setOverlay(OverlayTexture.NO_OVERLAY)
                            .setLight(state.lightCoords)
                            .setNormal(pose, 0, 0, 1);

                    buffer.addVertex(pose, width / 2, 0, 0)
                            .setColor(255, 255, 255, 255)
                            .setUv(1, 1)
                            .setOverlay(OverlayTexture.NO_OVERLAY)
                            .setLight(state.lightCoords)
                            .setNormal(pose, 0, 0, 1);

                    buffer.addVertex(pose, width / 2, height, 0)
                            .setColor(255, 255, 255, 255)
                            .setUv(1, 0)
                            .setOverlay(OverlayTexture.NO_OVERLAY)
                            .setLight(state.lightCoords)
                            .setNormal(pose, 0, 0, 1);

                    buffer.addVertex(pose, -width / 2, height, 0)
                            .setColor(255, 255, 255, 255)
                            .setUv(0, 0)
                            .setOverlay(OverlayTexture.NO_OVERLAY)
                            .setLight(state.lightCoords)
                            .setNormal(pose, 0, 0, 1);
                }
        );

        poseStack.popPose();
    }
}
