
package com.xanecraft.thehaunting;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.PoseStack;

public class WatcherRenderer
        extends EntityRenderer<WatcherEntity, EntityRenderState> {

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(
                    TheHaunting.MOD_ID,
                    "textures/entity/watcher.png"
            );

    private final WatcherModel model;

    public WatcherRenderer(EntityRendererProvider.Context context) {
        super(context);

        this.model = new WatcherModel(
                context.bakeLayer(WatcherModel.LAYER_LOCATION)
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
            net.minecraft.client.renderer.state.CameraRenderState camera
    ) {
        this.model.setupAnim(state);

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
    }
}
