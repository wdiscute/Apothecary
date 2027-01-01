package com.wdiscute.apothecary.blocks.moonbell;

import com.mojang.blaze3d.vertex.PoseStack;
import com.wdiscute.apothecary.blocks.AbstractFlowerRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;

public class MoonbellRenderer extends AbstractFlowerRenderer<MoonbellBlockEntity>
{
    public MoonbellRenderer(BlockEntityRendererProvider.Context context)
    {
        super(new MoonbellModel(context.bakeLayer(MoonbellModel.LAYER_LOCATION)));
    }

    @Override
    public void renderModel(MoonbellBlockEntity be, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay)
    {
        model.root.render(poseStack, bufferSource.getBuffer(RenderType.entityCutout(MoonbellModel.TEXTURE)), packedLight, packedOverlay);

        //leaves and stem in the biome's grass color
        model.root.render(poseStack, bufferSource.getBuffer(RenderType.entityTranslucentCull(MoonbellModel.GRASS_TEXTURE)), packedLight, packedOverlay, getGrassColor(be));

        //glow
        model.root.render(poseStack, bufferSource.getBuffer(RenderType.beaconBeam(MoonbellModel.GLOW_TEXTURE, true)), packedLight, packedOverlay);
    }
}
