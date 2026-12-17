
package com.xanecraft.thehaunting;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.SkeletonRenderState;
import net.minecraft.resources.Identifier;

public class CorpseHelmetModel extends EntityModel<SkeletonRenderState> {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(
                    Identifier.fromNamespaceAndPath(
                            TheHaunting.MOD_ID,
                            "corpse_helmet"
                    ),
                    "main"
            );

    public final ModelPart helmet;

    public CorpseHelmetModel(ModelPart root) {
        super(root);
        this.helmet = root.getChild("helmet");
    }

    @Override
    public void setupAnim(SkeletonRenderState state) {
        // The helmet remains completely still.
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild(
                "helmet",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(
                                -4.0F, -8.0F, -4.0F,
                                8.0F, 8.0F, 8.0F,
                                new CubeDeformation(1.0F)
                        ),
                PartPose.ZERO
        );

        return LayerDefinition.create(mesh, 64, 32);
    }
}
