package com.wdiscute.apothecary.blocks.snowpuff;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.wdiscute.apothecary.blocks.AbstractFlowerRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.neoforged.neoforge.client.model.pipeline.VertexConsumerWrapper;

public class SnowpuffRenderer extends AbstractFlowerRenderer<SnowpuffBlockEntity>
{
    public SnowpuffRenderer(BlockEntityRendererProvider.Context context)
    {
        super(new SnowpuffModel(context.bakeLayer(SnowpuffModel.LAYER_LOCATION)));
    }

    @Override
    public void renderModel(SnowpuffBlockEntity be, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay)
    {
        model.root.render(poseStack, getConsumer(bufferSource, RenderType.entityCutout(SnowpuffModel.TEXTURE)), packedLight, packedOverlay);

        //leaves and stem in the biome's grass color
        model.root.render(poseStack, getConsumer(bufferSource, RenderType.entityTranslucentCull(SnowpuffModel.GRASS_TEXTURE)), packedLight, packedOverlay, getGrassColor(be));
    }

    public VertexConsumer getConsumer(MultiBufferSource bufferSource, RenderType renderType)
    {
        //all normals up, no directional shading
        return new VertexConsumerWrapper(bufferSource.getBuffer(renderType))
        {
            @Override
            public VertexConsumer setNormal(float x, float y, float z)
            {
                return super.setNormal(0, 1, 0);
            }
        };
    }
}
