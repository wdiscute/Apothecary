package com.wdiscute.apothecary.blocks.snowpuff;

import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.blocks.AbstractFlowerBlockEntity;
import com.wdiscute.apothecary.blocks.AbstractFlowerModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class SnowpuffModel extends AbstractFlowerModel
{
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Apothecary.rl("snowpuff"), "main");

    public static final ResourceLocation TEXTURE = Apothecary.rl("textures/entity/snowpuff.png");
    public static final ResourceLocation GRASS_TEXTURE = Apothecary.rl("textures/entity/snowpuff_grass.png");

    public final ModelPart stem;
    public final ModelPart puff;

    public SnowpuffModel(ModelPart root)
    {
        super(root);
        this.stem = root.getChild("stem");
        this.puff = stem.getChild("puff");
    }

    public static LayerDefinition createBodyLayer()
    {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition stem = partdefinition.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 48).addBox(-0.5F, -10.0F, -0.5F, 1.0F, 10.0F, 1.0F).texOffs(0, 48).addBox(-0.5F, -13.0F, -0.5F, 1.0F, 3.0F, 1.0F), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition left_leaf = stem.addOrReplaceChild("left_leaf", CubeListBuilder.create().texOffs(4, 48).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 3.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -2.5F, 0.0F, 0.6981F, -1.3963F, 0.0F));
        PartDefinition left_leaf_middle = left_leaf.addOrReplaceChild("left_leaf_middle", CubeListBuilder.create().texOffs(10, 48).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 3.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.8378F, 0.0F, 0.0F));
        left_leaf_middle.addOrReplaceChild("left_leaf_tip", CubeListBuilder.create().texOffs(16, 48).addBox(-1.5F, -4.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.9599F, 0.0F, 0.0F));
        PartDefinition right_leaf = stem.addOrReplaceChild("right_leaf", CubeListBuilder.create().texOffs(4, 48).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 3.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.6981F, 1.7802F, 0.0F));
        PartDefinition right_leaf_middle = right_leaf.addOrReplaceChild("right_leaf_middle", CubeListBuilder.create().texOffs(10, 48).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 3.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.8378F, 0.0F, 0.0F));
        right_leaf_middle.addOrReplaceChild("right_leaf_tip", CubeListBuilder.create().texOffs(16, 48).addBox(-1.5F, -4.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.9599F, 0.0F, 0.0F));

        PartDefinition puff = stem.addOrReplaceChild("puff", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F), PartPose.offsetAndRotation(0.0F, -9.5F, 0.0F, 0.0F, 0.1396F, 0.0F));
        puff.addOrReplaceChild("puff_front", CubeListBuilder.create().texOffs(20, 16).addBox(-4.0F, -7.0F, -3.0F, 8.0F, 8.0F, 0.0F).texOffs(0, 16).addBox(-4.0F, -7.0F, -1.0F, 8.0F, 8.0F, 0.0F).texOffs(0, 16).addBox(-4.0F, -7.0F, 1.0F, 8.0F, 8.0F, 0.0F).texOffs(20, 16).addBox(-4.0F, -7.0F, 3.0F, 8.0F, 8.0F, 0.0F), PartPose.offset(0.0F, 0.0F, 0.0F));
        puff.addOrReplaceChild("puff_side", CubeListBuilder.create().texOffs(20, 26).addBox(-4.0F, -7.0F, -3.0F, 8.0F, 8.0F, 0.0F).texOffs(0, 26).addBox(-4.0F, -7.0F, -1.0F, 8.0F, 8.0F, 0.0F).texOffs(0, 26).addBox(-4.0F, -7.0F, 1.0F, 8.0F, 8.0F, 0.0F).texOffs(20, 26).addBox(-4.0F, -7.0F, 3.0F, 8.0F, 8.0F, 0.0F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));
        puff.addOrReplaceChild("puff_flat", CubeListBuilder.create().texOffs(0, 36).addBox(-4.0F, -6.0F, -4.0F, 8.0F, 0.0F, 8.0F).texOffs(24, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 0.0F, 8.0F).texOffs(24, 0).addBox(-4.0F, -2.0F, -4.0F, 8.0F, 0.0F, 8.0F).texOffs(24, 36).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 0.0F, 8.0F), PartPose.offset(0.0F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void animateFlower(AbstractFlowerBlockEntity be, float partialTick)
    {
        float time = be.getAnimationTime(partialTick);
        float bendX = be.getBendX(partialTick);
        float bendZ = be.getBendZ(partialTick);
        float stemX = be.getStemX(partialTick);
        float stemZ = be.getStemZ(partialTick);

        tilt(stem, Mth.sin(time * 0.05F) * 0.03F + stemX * 0.25F, Mth.cos(time * 0.04F) * 0.03F + stemZ * 0.25F);

        puff.y += Mth.sin(time * 0.1F) * 0.3F;
        tilt(puff, Mth.sin(time * 0.05F - 0.8F) * 0.06F + bendX * 0.3F, Mth.cos(time * 0.04F - 0.8F) * 0.06F + bendZ * 0.3F);

        float growth = be.getGrowth(partialTick);
        puff.y -= 3 * (1 - growth);
        scale(puff, growth);

        float bloom = be.getBloom(partialTick);
        scale(puff.getChild("puff_front"), bloom);
        scale(puff.getChild("puff_side"), bloom);
        scale(puff.getChild("puff_flat"), bloom);

        bounce(stem.getChild("left_leaf"), "left", time, stemX);
        bounce(stem.getChild("right_leaf"), "right", time + 15, -stemX);
    }

    public void bounce(ModelPart leaf, String side, float time, float bend)
    {
        ModelPart middle = leaf.getChild(side + "_leaf_middle");
        leaf.xRot += Mth.sin(time * 0.1F) * 0.04F + bend * 0.1F;
        middle.xRot += Mth.sin(time * 0.1F - 0.6F) * 0.06F + bend * 0.15F;
        middle.getChild(side + "_leaf_tip").xRot += Mth.sin(time * 0.1F - 1.2F) * 0.1F + bend * 0.2F;
    }
}
