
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
        extends EntityRenderer<SkeletonCorpseEntity, SkeletonCorpseRenderer.CorpseRenderState> {

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(
                    "minecraft",
                    "textures/entity/skeleton/skeleton.png"
            );

    private final StaticSkeletonModel model;

    public SkeletonCorpseRenderer(EntityRendererProvider.Context context) {
        super(context);

        this.model = new StaticSkeletonModel(
                context.bakeLayer(ModelLayers.SKELETON)
        );
    }

    public static class CorpseRenderState extends SkeletonRenderState {
        public int corpsePose;
    }

    @Override
    public CorpseRenderState createRenderState() {
        return new CorpseRenderState();
    }

    @Override
    public void extractRenderState(
            SkeletonCorpseEntity entity,
            CorpseRenderState state,
            float partialTick
    ) {
        super.extractRenderState(entity, state, partialTick);
        state.corpsePose = entity.getCorpsePose();
    }

    @Override
    public void submit(
            CorpseRenderState state,
            PoseStack poseStack,
            SubmitNodeCollector collector,
            CameraRenderState camera
    ) {
        poseStack.pushPose();

        this.model.resetPose();

        float sink = state.corpsePose <= 3 ? -0.70F : -0.45F;

        // Special buried legs pose.
        if (state.corpsePose == 6) {

            // One leg kicks outward.
            this.model.rightLeg.xRot = -1.15F;
            this.model.rightLeg.yRot = -0.55F;
            this.model.rightLeg.zRot = -0.35F;

            // The other leg sticks upward at a different angle.
            this.model.leftLeg.xRot = 1.35F;
            this.model.leftLeg.yRot = 0.65F;
            this.model.leftLeg.zRot = 0.25F;
        }

        poseStack.translate(0.0F, sink, 0.0F);

        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.translate(0.0F, -1.501F, 0.0F);

        poseStack.translate(0.0F, 0.75F, 0.0F);

        switch (state.corpsePose) {
            case 0 -> poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
            case 1 -> poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
            case 2 -> poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
            case 3 -> poseStack.mulPose(Axis.ZP.rotationDegrees(-90.0F));

            // Upside-down and partly buried.
            case 4 -> {
                poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F));
                poseStack.translate(0.0F, -0.45F, 0.0F);
            }

            // Deeply buried.
            case 5 -> {
                poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
                poseStack.translate(0.0F, -0.55F, 0.0F);
            }

            // Legs sticking out in a frozen mid-flail.
            case 6 -> {
                poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
                poseStack.translate(0.0F, -0.65F, 0.0F);
            }

            default -> poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
        }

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

    private static class StaticSkeletonModel
            extends SkeletonModel<CorpseRenderState> {

        public StaticSkeletonModel(
                net.minecraft.client.model.geom.ModelPart root
        ) {
            super(root);
        }

        @Override
        public void setupAnim(CorpseRenderState state) {
            // Corpses never animate.
        }
    }
}
