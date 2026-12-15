
package com.xanecraft.thehaunting;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.Identifier;

public class GhostModel extends EntityModel<EntityRenderState> {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(
                    Identifier.fromNamespaceAndPath(
                            TheHaunting.MOD_ID,
                            "ghost"
                    ),
                    "main"
            );

    public GhostModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {

        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Large rounded ghost head.
        root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4, -8, -4, 8, 8, 8),
                PartPose.offset(0, -7, 0)
        );

        // Broad upper robe.
        root.addOrReplaceChild(
                "upper_robe",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .addBox(-5, -2, -3, 10, 9, 6),
                PartPose.ZERO
        );

        // Flowing middle robe.
        root.addOrReplaceChild(
                "middle_robe",
                CubeListBuilder.create()
                        .texOffs(32, 16)
                        .addBox(-5, 0, -3, 10, 9, 6),
                PartPose.offset(0, 5, 0)
        );

        // Narrower lower robe.
        root.addOrReplaceChild(
                "lower_robe",
                CubeListBuilder.create()
                        .texOffs(0, 32)
                        .addBox(-4, 0, -2, 8, 7, 4),
                PartPose.offset(0, 12, 0)
        );

        // Ragged trailing edges.
        root.addOrReplaceChild(
                "left_tail",
                CubeListBuilder.create()
                        .texOffs(24, 32)
                        .addBox(-2, 0, -2, 3, 8, 3),
                PartPose.offset(-3, 17, 0)
        );

        root.addOrReplaceChild(
                "middle_tail",
                CubeListBuilder.create()
                        .texOffs(36, 32)
                        .addBox(-2, 0, -2, 4, 9, 3),
                PartPose.offset(0, 17, 0)
        );

        root.addOrReplaceChild(
                "right_tail",
                CubeListBuilder.create()
                        .texOffs(48, 32)
                        .addBox(-1, 0, -2, 3, 7, 3),
                PartPose.offset(3, 17, 0)
        );

        // Long, drooping left arm.
        root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create()
                        .texOffs(40, 0)
                        .addBox(-2, -1, -2, 3, 12, 3),
                PartPose.offsetAndRotation(
                        5, -1, 0,
                        0.0F, 0.0F, -0.25F
                )
        );

        // Long, drooping right arm.
        root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create()
                        .texOffs(40, 0)
                        .addBox(-1, -1, -2, 3, 12, 3),
                PartPose.offsetAndRotation(
                        -5, -1, 0,
                        0.0F, 0.0F, 0.25F
                )
        );

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(EntityRenderState state) {
        super.setupAnim(state);
    }
}
