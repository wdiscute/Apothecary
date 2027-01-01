package com.wdiscute.apothecary.blocks.duskplume;

import com.mojang.blaze3d.vertex.PoseStack;
import com.wdiscute.apothecary.blocks.AbstractFlowerRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;

public class DuskplumeRenderer extends AbstractFlowerRenderer<DuskplumeBlockEntity>
{
    public DuskplumeRenderer(BlockEntityRendererProvider.Context context)
    {
        super(new DuskplumeModel(context.bakeLayer(DuskplumeModel.LAYER_LOCATION)));
    }

    @Override
    public void renderModel(DuskplumeBlockEntity be, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay)
    {
        model.root.render(poseStack, bufferSource.getBuffer(RenderType.entityCutout(DuskplumeModel.TEXTURE)), packedLight, packedOverlay);

        //leaves and stem in the biome's grass color
        model.root.render(poseStack, bufferSource.getBuffer(RenderType.entityTranslucentCull(DuskplumeModel.GRASS_TEXTURE)), packedLight, packedOverlay, getGrassColor(be));
    }
}
