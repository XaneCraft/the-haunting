
package com.xanecraft.thehaunting;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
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

        poseStack.mulPose(camera.orientation);

        collector.submitCustomGeometry(
                poseStack,
                net.minecraft.client.renderer.rendertype.RenderTypes.entityTranslucent(TEXTURE),
                (pose, consumer) -> {
                    float width = 0.8F;
                    float height = 1.6F;

                    consumer.addVertex(pose, -width / 2, 0, 0)
                            .setColor(255, 255, 255, 255)
                            .setUv(0, 1);

                    consumer.addVertex(pose, width / 2, 0, 0)
                            .setColor(255, 255, 255, 255)
                            .setUv(1, 1);

                    consumer.addVertex(pose, width / 2, height, 0)
                            .setColor(255, 255, 255, 255)
                            .setUv(1, 0);

                    consumer.addVertex(pose, -width / 2, height, 0)
                            .setColor(255, 255, 255, 255)
                            .setUv(0, 0);
                }
        );

        poseStack.popPose();
    }
}
