package com.wdiscute.apothecary.blocks;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.phys.AABB;

public abstract class AbstractFlowerRenderer<T extends AbstractFlowerBlockEntity> implements BlockEntityRenderer<T>
{
    public AbstractFlowerModel model;

    public AbstractFlowerRenderer(AbstractFlowerModel model)
    {
        this.model = model;
    }

    //poseStack is already moved and rotated to the block
    public abstract void renderModel(T be, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay);

    //named after the block, each variation has its own
    public ResourceLocation getTexture(T be, String suffix)
    {
        return BuiltInRegistries.BLOCK.getKey(be.getBlockState().getBlock()).withPath(o -> "textures/entity/" + o + suffix + ".png");
    }

    public int getGrassColor(T be)
    {
        return FastColor.ARGB32.opaque(BiomeColors.getAverageGrassColor(be.getLevel(), be.getBlockPos()));
    }

    @Override
    public void render(T be, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay)
    {
        poseStack.pushPose();

        //entity model space, y down with the ground at 24
        poseStack.translate(0.5F, 1.5F, 0.5F);
        poseStack.mulPose(Axis.YP.rotationDegrees(-be.getBlockState().getValue(AbstractFlowerBlock.FACING).toYRot()));
        poseStack.scale(-1.0F, -1.0F, 1.0F);

        model.root.getAllParts().forEach(ModelPart::resetPose);
        model.animateFlower(be, partialTick);
        renderModel(be, partialTick, poseStack, bufferSource, packedLight, packedOverlay);

        poseStack.popPose();
    }

    @Override
    public AABB getRenderBoundingBox(T be)
    {
        //taller and wider than a block
        return new AABB(be.getBlockPos()).inflate(0.5).expandTowards(0, 0.5, 0);
    }
}
