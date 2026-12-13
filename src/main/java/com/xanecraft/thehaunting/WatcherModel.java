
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

public class WatcherModel extends EntityModel<EntityRenderState> {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(
                    Identifier.fromNamespaceAndPath(
                            TheHaunting.MOD_ID,
                            "watcher"
                    ),
                    "main"
            );

    public WatcherModel(ModelPart root) {
        super(root);

        // Make the silhouette narrower and taller.
        root.getChild("head").xScale = 0.85F;
        root.getChild("head").yScale = 0.95F;
        root.getChild("head").zScale = 0.85F;

        root.getChild("body").xScale = 0.70F;
        root.getChild("body").yScale = 1.15F;
        root.getChild("body").zScale = 0.80F;

        root.getChild("right_arm").xScale = 0.65F;
        root.getChild("right_arm").yScale = 1.20F;
        root.getChild("right_arm").zScale = 0.75F;

        root.getChild("left_arm").xScale = 0.65F;
        root.getChild("left_arm").yScale = 1.20F;
        root.getChild("left_arm").zScale = 0.75F;

        root.getChild("right_leg").xScale = 0.65F;
        root.getChild("right_leg").yScale = 1.25F;
        root.getChild("right_leg").zScale = 0.75F;

        root.getChild("left_leg").xScale = 0.65F;
        root.getChild("left_leg").yScale = 1.25F;
        root.getChild("left_leg").zScale = 0.75F;
    }

    public static LayerDefinition createBodyLayer() {

        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Head: standard Minecraft skin UV.
        root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4, -8, -4, 8, 8, 8),
                PartPose.ZERO
        );

        // Body: standard torso UV.
        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(16, 16)
                        .addBox(-4, 0, -2, 8, 12, 4),
                PartPose.ZERO
        );

        // Right arm.
        root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create()
                        .texOffs(40, 16)
                        .addBox(-3, -2, -2, 4, 12, 4),
                PartPose.offset(-5, 2, 0)
        );

        // Left arm.
        root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create()
                        .texOffs(32, 48)
                        .addBox(-1, -2, -2, 4, 12, 4),
                PartPose.offset(5, 2, 0)
        );

        // Right leg.
        root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .addBox(-2, 0, -2, 4, 12, 4),
                PartPose.offset(-1, 12, 0)
        );

        // Left leg.
        root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create()
                        .texOffs(16, 48)
                        .addBox(-2, 0, -2, 4, 12, 4),
                PartPose.offset(1, 12, 0)
        );

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(EntityRenderState state) {
        super.setupAnim(state);
    }
}
