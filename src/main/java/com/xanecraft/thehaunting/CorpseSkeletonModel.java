
package com.xanecraft.thehaunting;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.SkeletonRenderState;
import net.minecraft.resources.Identifier;

public class CorpseSkeletonModel extends EntityModel<SkeletonRenderState> {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(
                    Identifier.fromNamespaceAndPath(
                            TheHaunting.MOD_ID,
                            "corpse_skeleton"
                    ),
                    "main"
            );

    public final ModelPart head;
    public final ModelPart body;

    public final ModelPart rightArm;
    public final ModelPart leftArm;

    public final ModelPart rightUpperLeg;
    public final ModelPart leftUpperLeg;

    public final ModelPart rightLowerLeg;
    public final ModelPart leftLowerLeg;

    public final ModelPart rightFoot;
    public final ModelPart leftFoot;

    public CorpseSkeletonModel(ModelPart root) {
        super(root);

        this.head = root.getChild("head");
        this.body = root.getChild("body");

        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");

        this.rightUpperLeg = root.getChild("right_upper_leg");
        this.leftUpperLeg = root.getChild("left_upper_leg");

        this.rightLowerLeg =
                rightUpperLeg.getChild("right_lower_leg");

        this.leftLowerLeg =
                leftUpperLeg.getChild("left_lower_leg");

        this.rightFoot =
                rightLowerLeg.getChild("right_foot");

        this.leftFoot =
                leftLowerLeg.getChild("left_foot");
    }

    @Override
    public void setupAnim(SkeletonRenderState state) {
        // Do not animate or overwrite the corpse poses.
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4, -8, -4, 8, 8, 8),
                PartPose.offset(0, 0, 0)
        );

        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(16, 16)
                        .addBox(-4, 0, -2, 8, 12, 4),
                PartPose.offset(0, 0, 0)
        );

        root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create()
                        .texOffs(40, 16)
                        .addBox(-1, 0, -1, 2, 12, 2),
                PartPose.offset(-5, 2, 0)
        );

        root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create()
                        .texOffs(40, 16)
                        .mirror()
                        .addBox(-1, 0, -1, 2, 12, 2),
                PartPose.offset(5, 2, 0)
        );

        PartDefinition rightLeg = root.addOrReplaceChild(
                "right_upper_leg",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .addBox(-1, 0, -1, 2, 6, 2),
                PartPose.offset(-2, 12, 0)
        );

        PartDefinition rightLowerLeg = rightLeg.addOrReplaceChild(
                "right_lower_leg",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .addBox(-1, 0, -1, 2, 6, 2),
                PartPose.offset(0, 6, 0)
        );

        rightLowerLeg.addOrReplaceChild(
                "right_foot",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .addBox(-1, 0, -1, 2, 2, 2),
                PartPose.offset(0, 6, 0)
        );

        PartDefinition leftLeg = root.addOrReplaceChild(
                "left_upper_leg",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .mirror()
                        .addBox(-1, 0, -1, 2, 6, 2),
                PartPose.offset(2, 12, 0)
        );

        PartDefinition leftLowerLeg = leftLeg.addOrReplaceChild(
                "left_lower_leg",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .mirror()
                        .addBox(-1, 0, -1, 2, 6, 2),
                PartPose.offset(0, 6, 0)
        );

        leftLowerLeg.addOrReplaceChild(
                "left_foot",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .mirror()
                        .addBox(-1, 0, -1, 2, 2, 2),
                PartPose.offset(0, 6, 0)
        );

        return LayerDefinition.create(mesh, 64, 32);
    }
}
