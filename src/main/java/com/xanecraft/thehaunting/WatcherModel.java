
package com.xanecraft.thehaunting;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.EntityRenderState;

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
    }

    public static LayerDefinition createBodyLayer() {

        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Head
        root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-3, -8, -3, 6, 8, 6),
                PartPose.ZERO
        );

        // Thin torso
        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .addBox(-3, 0, -1.5F, 6, 15, 3),
                PartPose.ZERO
        );

        // Arms
        root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create()
                        .texOffs(20, 16)
                        .addBox(-1, 0, -1, 2, 18, 2),
                PartPose.offset(4, 0, 0)
        );

        root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create()
                        .texOffs(28, 16)
                        .addBox(-1, 0, -1, 2, 18, 2),
                PartPose.offset(-4, 0, 0)
        );

        // Long legs
        root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create()
                        .texOffs(36, 16)
                        .addBox(-1, 0, -1.5F, 2, 15, 3),
                PartPose.offset(2, 15, 0)
        );

        root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create()
                        .texOffs(46, 16)
                        .addBox(-1, 0, -1.5F, 2, 15, 3),
                PartPose.offset(-2, 15, 0)
        );

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(EntityRenderState state) {
        super.setupAnim(state);
    }
}
