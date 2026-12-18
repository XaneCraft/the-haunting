
package com.xanecraft.thehaunting;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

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

    private static final Identifier IRON_HELMET_TEXTURE =
            Identifier.fromNamespaceAndPath(
                    "minecraft",
                    "textures/models/armor/iron_layer_1.png"
            );

    private final CorpseSkeletonModel model;
    private final CorpseHelmetModel helmetModel;

    public SkeletonCorpseRenderer(EntityRendererProvider.Context context) {
        super(context);

        this.model = new CorpseSkeletonModel(
                context.bakeLayer(CorpseSkeletonModel.LAYER_LOCATION)
        );

        this.helmetModel = new CorpseHelmetModel(
                context.bakeLayer(CorpseHelmetModel.LAYER_LOCATION)
        );
    }

    public static class CorpseRenderState extends SkeletonRenderState {
        public int corpsePose;
        public boolean hasHelmet;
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
        state.hasHelmet = entity.hasHelmet();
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

        float sink = -0.75F;

        // Frozen flailing arm variations.
        switch (state.corpsePose) {
            case 0 -> {
                this.model.rightArm.xRot = -1.8F;
                this.model.leftArm.xRot = 1.8F;
            }

            case 1 -> {
                this.model.rightArm.xRot = 1.4F;
                this.model.leftArm.xRot = -1.4F;
                this.model.rightArm.zRot = -0.7F;
                this.model.leftArm.zRot = 0.7F;
            }

            case 2 -> {
                this.model.rightArm.xRot = -2.4F;
                this.model.leftArm.xRot = -0.5F;
                this.model.rightArm.zRot = -0.9F;
                this.model.leftArm.zRot = 0.9F;
            }

            case 3 -> {
                this.model.rightArm.xRot = 0.8F;
                this.model.leftArm.xRot = 2.5F;
                this.model.rightArm.zRot = 0.8F;
                this.model.leftArm.zRot = -0.8F;
            }

            case 4 -> {
                this.model.rightArm.xRot = -1.7F;
                this.model.leftArm.xRot = -1.7F;
                this.model.rightArm.zRot = -0.8F;
                this.model.leftArm.zRot = 0.8F;
            }

            case 5 -> {
                this.model.rightArm.xRot = 2.2F;
                this.model.leftArm.xRot = -2.2F;
                this.model.rightArm.zRot = 0.5F;
                this.model.leftArm.zRot = -0.5F;
            }

            case 6 -> {
                this.model.rightArm.xRot = -2.8F;
                this.model.leftArm.xRot = 2.8F;
                this.model.rightArm.zRot = -1.0F;
                this.model.leftArm.zRot = 1.0F;

                this.model.rightUpperLeg.xRot = -1.1F;
                this.model.rightLowerLeg.xRot = 1.4F;

                this.model.leftUpperLeg.xRot = 0.8F;
                this.model.leftLowerLeg.xRot = -1.2F;
            }
        }

        // Burial depth.
        if (state.corpsePose == 4) {
            sink = -0.85F;
        } else if (state.corpsePose == 5) {
            sink = -0.95F;
        } else if (state.corpsePose == 6) {
            sink = -1.0F;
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

            case 4 -> {
                poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F));
                poseStack.translate(0.0F, -0.45F, 0.0F);
            }

            case 5 -> {
                poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
                poseStack.translate(0.0F, -0.55F, 0.0F);
            }

            case 6 -> {
                poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
                poseStack.translate(0.0F, -0.65F, 0.0F);
            }

            default -> poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
        }

        poseStack.translate(0.0F, -0.75F, 0.0F);

        // Render the skeleton.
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

        // Render an iron helmet on selected skeletons.
        if (state.hasHelmet) {
            this.helmetModel.resetPose();

            collector.submitModel(
                    this.helmetModel,
                    state,
                    poseStack,
                    RenderTypes.entityCutout(IRON_HELMET_TEXTURE),
                    state.lightCoords,
                    OverlayTexture.NO_OVERLAY,
                    -1,
                    null,
                    state.outlineColor,
                    null
            );
        }

        poseStack.popPose();
    }
}
