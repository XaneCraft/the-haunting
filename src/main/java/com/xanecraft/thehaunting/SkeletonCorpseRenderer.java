
package com.xanecraft.thehaunting;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.monster.skeleton.SkeletonModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.SkeletonRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class SkeletonCorpseRenderer
        extends EntityRenderer<SkeletonCorpseEntity, SkeletonRenderState> {

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(
                    "minecraft",
                    "textures/entity/skeleton/skeleton.png"
            );

    private final SkeletonModel<SkeletonRenderState> model;

    public SkeletonCorpseRenderer(EntityRendererProvider.Context context) {
        super(context);

        this.model = new SkeletonModel<>(
                context.bakeLayer(ModelLayers.SKELETON)
        );
    }

    @Override
    public SkeletonRenderState createRenderState() {
        return new SkeletonRenderState();
    }

    @Override
    public void submit(
            SkeletonRenderState state,
            PoseStack poseStack,
            SubmitNodeCollector collector,
            CameraRenderState camera
    ) {
        poseStack.pushPose();

        // Reset the model to its original pose.
        // Do NOT run the normal skeleton animation.
        this.model.resetPose();

        // Position the corpse near the ground.
        poseStack.translate(0.0F, -0.5F, 0.0F);

        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.translate(0.0F, -1.501F, 0.0F);

        // Lay the skeleton on its side.
        poseStack.translate(0.0F, 0.75F, 0.0F);
        poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
        poseStack.translate(0.0F, -0.75F, 0.0F);

        collector.submitModel(
                this.model,
                state,
                poseStack,
                RenderTypes.entityCutout(TEXTURE),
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
