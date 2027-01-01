package com.wdiscute.apothecary.blocks.duskplume;

import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.blocks.AbstractFlowerBlockEntity;
import com.wdiscute.apothecary.blocks.AbstractFlowerModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class DuskplumeModel extends AbstractFlowerModel
{
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Apothecary.rl("duskplume"), "main");

    public static final ResourceLocation TEXTURE = Apothecary.rl("textures/entity/duskplume.png");
    public static final ResourceLocation GRASS_TEXTURE = Apothecary.rl("textures/entity/duskplume_grass.png");

    public final ModelPart leaves;
    public final ModelPart stem;
    public final ModelPart flower;
    public final ModelPart tip;

    public DuskplumeModel(ModelPart root)
    {
        super(root);
        this.leaves = root.getChild("leaves");
        this.stem = root.getChild("stem");
        this.flower = stem.getChild("flower");
        this.tip = flower.getChild("tip");
    }

    public static LayerDefinition createBodyLayer()
    {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition leaves = partdefinition.addOrReplaceChild("leaves", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition leaf_1 = leaves.addOrReplaceChild("leaf_1", CubeListBuilder.create().texOffs(12, 0).addBox(-2.5F, -5.0F, 0.0F, 5.0F, 5.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.75F, 0.5F, 0.0F));
        leaf_1.addOrReplaceChild("leaf_tip", CubeListBuilder.create().texOffs(12, 5).addBox(-2.5F, -4.0F, 0.0F, 5.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.95F, 0.0F, 0.0F));
        PartDefinition leaf_2 = leaves.addOrReplaceChild("leaf_2", CubeListBuilder.create().texOffs(22, 0).addBox(-2.5F, -5.0F, 0.0F, 5.0F, 5.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -0.6F, 0.0F, 0.9F, 2.0F, 0.0F));
        leaf_2.addOrReplaceChild("leaf_tip", CubeListBuilder.create().texOffs(22, 5).addBox(-2.5F, -4.0F, 0.0F, 5.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.8F, 0.0F, 0.0F));
        PartDefinition leaf_3 = leaves.addOrReplaceChild("leaf_3", CubeListBuilder.create().texOffs(12, 0).addBox(-2.5F, -5.0F, 0.0F, 5.0F, 5.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -0.55F, 0.0F, 0.7F, 3.6F, 0.0F));
        leaf_3.addOrReplaceChild("leaf_tip", CubeListBuilder.create().texOffs(12, 5).addBox(-2.5F, -4.0F, 0.0F, 5.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 1.05F, 0.0F, 0.0F));
        PartDefinition leaf_4 = leaves.addOrReplaceChild("leaf_4", CubeListBuilder.create().texOffs(22, 0).addBox(-2.5F, -5.0F, 0.0F, 5.0F, 5.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -0.65F, 0.0F, 0.85F, 5.2F, 0.0F));
        leaf_4.addOrReplaceChild("leaf_tip", CubeListBuilder.create().texOffs(22, 5).addBox(-2.5F, -4.0F, 0.0F, 5.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.85F, 0.0F, 0.0F));

        PartDefinition stem = partdefinition.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -10.0F, -0.5F, 1.0F, 10.0F, 1.0F), PartPose.offset(0.0F, 24.0F, 0.0F));
        stem.addOrReplaceChild("stem_leaf_1", CubeListBuilder.create().texOffs(20, 11).addBox(-1.5F, -5.0F, 0.0F, 3.0F, 5.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -3.5F, 0.0F, 0.9F, 1.2F, 0.0F));
        stem.addOrReplaceChild("stem_leaf_2", CubeListBuilder.create().texOffs(26, 11).addBox(-1.5F, -5.0F, 0.0F, 3.0F, 5.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -5.5F, 0.0F, 0.8F, 3.3F, 0.0F));
        stem.addOrReplaceChild("stem_leaf_3", CubeListBuilder.create().texOffs(20, 11).addBox(-1.5F, -5.0F, 0.0F, 3.0F, 5.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -7.5F, 0.0F, 0.95F, 5.4F, 0.0F));

        PartDefinition flower = stem.addOrReplaceChild("flower", CubeListBuilder.create().texOffs(4, 0).addBox(-0.5F, -7.0F, -0.5F, 1.0F, 7.0F, 1.0F), PartPose.offset(0.0F, -10.0F, 0.0F));

        flower.addOrReplaceChild("low_petal_1", CubeListBuilder.create().texOffs(20, 20).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -3.5F, 0.0F, 0.6F, 0.2F, 0.15F));
        flower.addOrReplaceChild("low_petal_2", CubeListBuilder.create().texOffs(26, 20).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -3.2F, 0.0F, 0.7F, 1.75F, -0.1F));
        flower.addOrReplaceChild("low_petal_3", CubeListBuilder.create().texOffs(20, 24).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -3.6F, 0.0F, 0.6F, 3.35F, 0.1F));
        flower.addOrReplaceChild("low_petal_4", CubeListBuilder.create().texOffs(26, 24).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -3.3F, 0.0F, 0.7F, 4.9F, -0.15F));

        flower.addOrReplaceChild("middle_petal_1", CubeListBuilder.create().texOffs(26, 24).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.6F, 0.95F, 0.1F));
        flower.addOrReplaceChild("middle_petal_2", CubeListBuilder.create().texOffs(20, 20).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -5.7F, 0.0F, 0.7F, 2.55F, -0.15F));
        flower.addOrReplaceChild("middle_petal_3", CubeListBuilder.create().texOffs(26, 20).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -6.1F, 0.0F, 0.6F, 4.1F, 0.15F));
        flower.addOrReplaceChild("middle_petal_4", CubeListBuilder.create().texOffs(20, 24).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -5.8F, 0.0F, 0.7F, 5.7F, -0.1F));

        flower.addOrReplaceChild("high_petal_1", CubeListBuilder.create().texOffs(0, 24).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 3.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -7.5F, 0.0F, 0.6F, 0.1F, -0.1F));
        flower.addOrReplaceChild("high_petal_2", CubeListBuilder.create().texOffs(6, 24).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 3.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -7.8F, 0.0F, 0.5F, 2.2F, 0.1F));
        flower.addOrReplaceChild("high_petal_3", CubeListBuilder.create().texOffs(0, 24).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 3.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -7.6F, 0.0F, 0.6F, 4.3F, 0.1F));

        PartDefinition tip = flower.addOrReplaceChild("tip", CubeListBuilder.create().texOffs(8, 0).addBox(-0.5F, -6.0F, -0.5F, 1.0F, 6.0F, 1.0F), PartPose.offset(0.0F, -7.0F, 0.0F));
        tip.addOrReplaceChild("buds_1", CubeListBuilder.create().texOffs(0, 11).addBox(-2.5F, -8.0F, 0.0F, 5.0F, 8.0F, 0.0F), PartPose.rotation(0.0F, 0.4F, 0.0F));
        tip.addOrReplaceChild("buds_2", CubeListBuilder.create().texOffs(10, 11).addBox(-2.5F, -8.0F, 0.0F, 5.0F, 8.0F, 0.0F), PartPose.rotation(0.0F, 1.97F, 0.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void animateFlower(AbstractFlowerBlockEntity be, float partialTick)
    {
        float time = be.getAnimationTime(partialTick);
        float bendX = be.getBendX(partialTick);
        float bendZ = be.getBendZ(partialTick);
        float stemX = be.getStemX(partialTick);
        float stemZ = be.getStemZ(partialTick);

        tilt(stem, Mth.sin(time * 0.06F) * 0.02F + stemX * 0.15F, Mth.cos(time * 0.045F) * 0.02F + stemZ * 0.15F);
        tilt(flower, Mth.sin(time * 0.06F - 0.6F) * 0.035F + bendX * 0.25F, Mth.cos(time * 0.045F - 0.6F) * 0.03F + bendZ * 0.25F);
        tilt(tip, Mth.sin(time * 0.06F - 1.2F) * 0.06F + bendX * 0.3F, Mth.cos(time * 0.045F - 1.2F) * 0.05F + bendZ * 0.3F);

        float growth = be.getGrowth(partialTick);
        scale(tip.getChild("buds_1"), growth);
        scale(tip.getChild("buds_2"), growth);

        float bloom = be.getBloom(partialTick);
        for (int i = 1; i <= 4; i++)
        {
            scale(flower.getChild("low_petal_" + i), bloom);
            scale(flower.getChild("middle_petal_" + i), bloom);
        }
        for (int i = 1; i <= 3; i++)
            scale(flower.getChild("high_petal_" + i), bloom);

        for (int i = 1; i <= 4; i++)
        {
            ModelPart leaf = leaves.getChild("leaf_" + i);
            leaf.xRot += Mth.sin(time * 0.05F + i * 1.5F) * 0.03F + stemX * 0.06F;
            leaf.getChild("leaf_tip").xRot += Mth.sin(time * 0.05F + i * 1.5F - 0.8F) * 0.06F + stemX * 0.1F;
        }

        for (int i = 1; i <= 3; i++)
            stem.getChild("stem_leaf_" + i).xRot += Mth.sin(time * 0.055F + i * 1.7F) * 0.05F + stemX * 0.1F;
    }
}
