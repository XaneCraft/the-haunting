
package com.xanecraft.thehaunting;

import com.mojang.blaze3d.vertex.PoseStack;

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

    private final GhostModel model;

    public GhostRenderer(EntityRendererProvider.Context context) {
        super(context);

        this.model = new GhostModel(
                context.bakeLayer(GhostModel.LAYER_LOCATION)
        );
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

        // Preserve the image's upright orientation.
        poseStack.scale(-1.0F, -1.0F, 1.0F);

        this.model.setupAnim(state);

        collector.submitModel(
                this.model,
                state,
                poseStack,
                RenderTypes.entityTranslucent(TEXTURE),
                state.lightCoords,
                OverlayTexture.NO_OVERLAY,
                -1,
                null,
                state.outlineColor,
                null
        );

        poseStack.popPose();
    }
}
