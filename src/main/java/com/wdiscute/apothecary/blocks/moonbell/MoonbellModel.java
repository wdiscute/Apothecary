package com.wdiscute.apothecary.blocks.moonbell;

import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.blocks.AbstractFlowerBlockEntity;
import com.wdiscute.apothecary.blocks.AbstractFlowerModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class MoonbellModel extends AbstractFlowerModel
{
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Apothecary.rl("moonbell"), "main");

    public static final ResourceLocation TEXTURE = Apothecary.rl("textures/entity/moonbell.png");
    public static final ResourceLocation GRASS_TEXTURE = Apothecary.rl("textures/entity/moonbell_grass.png");
    public static final ResourceLocation GLOW_TEXTURE = Apothecary.rl("textures/entity/moonbell_glow.png");

    public final ModelPart[] stems = new ModelPart[7];
    public final ModelPart flower;
    public final ModelPart leaf;

    public MoonbellModel(ModelPart root)
    {
        super(root);
        ModelPart part = root.getChild("stem");
        for (int i = 0; i < 7; i++)
        {
            part = part.getChild("stem_" + (i + 1));
            stems[i] = part;
        }
        this.flower = part.getChild("flower");
        this.leaf = root.getChild("leaf");
    }

    public static LayerDefinition createBodyLayer()
    {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        partdefinition.addOrReplaceChild("small_flower", CubeListBuilder.create().texOffs(42, 30).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 0.0F), PartPose.offsetAndRotation(-3.0F, 23.0F, 2.6F, 0.9599F, -0.2094F, 0.1396F));
        partdefinition.addOrReplaceChild("gold_leaf", CubeListBuilder.create().texOffs(52, 30).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 3.0F, 0.0F), PartPose.offsetAndRotation(-2.8F, 24.2F, -1.0F, -0.4363F, -0.4363F, -0.4363F));

        PartDefinition stem = partdefinition.addOrReplaceChild("stem", CubeListBuilder.create(), PartPose.offset(-1.5F, 24.0F, 0.0F));
        PartDefinition stem_1 = stem.addOrReplaceChild("stem_1", CubeListBuilder.create().texOffs(0, 11).addBox(-1.5F, -5.0F, -1.5F, 3.0F, 6.0F, 3.0F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3491F));
        PartDefinition stem_2 = stem_1.addOrReplaceChild("stem_2", CubeListBuilder.create().texOffs(12, 11).addBox(-1.5F, -5.0F, -1.5F, 3.0F, 6.0F, 3.0F), PartPose.offsetAndRotation(0.0F, -5.0F, 0.05F, 0.0F, 0.0F, 0.2269F));
        PartDefinition stem_3 = stem_2.addOrReplaceChild("stem_3", CubeListBuilder.create().texOffs(24, 11).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 6.0F, 2.0F), PartPose.offsetAndRotation(0.0F, -5.0F, -0.05F, 0.0F, 0.0F, -0.4014F));
        PartDefinition stem_4 = stem_3.addOrReplaceChild("stem_4", CubeListBuilder.create().texOffs(32, 11).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 4.0F, 2.0F), PartPose.offsetAndRotation(0.0F, -5.0F, 0.05F, 0.0F, 0.0F, -0.5585F));
        PartDefinition stem_5 = stem_4.addOrReplaceChild("stem_5", CubeListBuilder.create().texOffs(40, 11).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 4.0F, 2.0F), PartPose.offsetAndRotation(0.0F, -3.0F, -0.05F, 0.0F, 0.0F, -0.6981F));
        PartDefinition stem_6 = stem_5.addOrReplaceChild("stem_6", CubeListBuilder.create().texOffs(48, 11).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 4.0F, 2.0F), PartPose.offsetAndRotation(0.0F, -3.0F, 0.05F, 0.0F, 0.0F, -0.6981F));
        PartDefinition stem_7 = stem_6.addOrReplaceChild("stem_7", CubeListBuilder.create().texOffs(56, 11).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 3.0F, 2.0F), PartPose.offsetAndRotation(0.0F, -3.0F, -0.05F, 0.0F, 0.0F, -0.7505F));

        PartDefinition flower = stem_7.addOrReplaceChild("flower", CubeListBuilder.create().texOffs(20, 20).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F).texOffs(36, 20).addBox(-2.0F, 1.0F, -2.0F, 4.0F, 5.0F, 4.0F), PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, 2.5307F));

        flower.addOrReplaceChild("inner_petal_1", CubeListBuilder.create().texOffs(0, 30).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 6.0F, 0.0F), PartPose.offsetAndRotation(0.0F, 0.8F, 1.7F, 0.192F, 0.0F, 0.0F));
        flower.addOrReplaceChild("inner_petal_2", CubeListBuilder.create().texOffs(8, 30).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 6.0F, 0.0F), PartPose.offsetAndRotation(1.7F, 0.8F, 0.0F, 0.192F, 1.5708F, 0.0F));
        flower.addOrReplaceChild("inner_petal_3", CubeListBuilder.create().texOffs(0, 30).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 6.0F, 0.0F), PartPose.offsetAndRotation(0.0F, 0.8F, -1.7F, 0.192F, 3.1416F, 0.0F));
        flower.addOrReplaceChild("inner_petal_4", CubeListBuilder.create().texOffs(8, 30).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 6.0F, 0.0F), PartPose.offsetAndRotation(-1.7F, 0.8F, 0.0F, 0.192F, 4.7124F, 0.0F));

        PartDefinition outer_petal_1 = flower.addOrReplaceChild("outer_petal_1", CubeListBuilder.create().texOffs(16, 30).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(1.0607F, 0.4F, 1.0607F, 0.8727F, 0.7854F, 0.0F));
        outer_petal_1.addOrReplaceChild("outer_petal_tip_1", CubeListBuilder.create().texOffs(16, 34).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 3.0F, 0.0F), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.5585F, 0.0F, 0.0F));
        PartDefinition outer_petal_2 = flower.addOrReplaceChild("outer_petal_2", CubeListBuilder.create().texOffs(16, 30).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(1.0607F, 0.4F, -1.0607F, 0.8727F, 2.3562F, 0.0F));
        outer_petal_2.addOrReplaceChild("outer_petal_tip_2", CubeListBuilder.create().texOffs(16, 34).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 3.0F, 0.0F), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.5585F, 0.0F, 0.0F));
        PartDefinition outer_petal_3 = flower.addOrReplaceChild("outer_petal_3", CubeListBuilder.create().texOffs(16, 30).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(-1.0607F, 0.4F, -1.0607F, 0.8727F, 3.927F, 0.0F));
        outer_petal_3.addOrReplaceChild("outer_petal_tip_3", CubeListBuilder.create().texOffs(16, 34).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 3.0F, 0.0F), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.5585F, 0.0F, 0.0F));
        PartDefinition outer_petal_4 = flower.addOrReplaceChild("outer_petal_4", CubeListBuilder.create().texOffs(16, 30).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 0.0F), PartPose.offsetAndRotation(-1.0607F, 0.4F, 1.0607F, 0.8727F, 5.4978F, 0.0F));
        outer_petal_4.addOrReplaceChild("outer_petal_tip_4", CubeListBuilder.create().texOffs(16, 34).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 3.0F, 0.0F), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.5585F, 0.0F, 0.0F));

        flower.addOrReplaceChild("drop_1", CubeListBuilder.create().texOffs(58, 30).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F), PartPose.offset(1.0F, 6.0F, 0.4F));
        flower.addOrReplaceChild("drop_2", CubeListBuilder.create().texOffs(58, 33).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F), PartPose.offset(-0.5F, 6.0F, -0.2F));

        PartDefinition leaf = partdefinition.addOrReplaceChild("leaf", CubeListBuilder.create().texOffs(22, 30).addBox(-2.5F, -6.0F, 0.0F, 5.0F, 6.0F, 0.0F), PartPose.offsetAndRotation(-0.5F, 23.9F, 0.0F, 0.9076F, -1.3614F, 0.0F));
        leaf.addOrReplaceChild("leaf_tip", CubeListBuilder.create().texOffs(32, 30).addBox(-2.5F, -5.0F, 0.0F, 5.0F, 5.0F, 0.0F), PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.8378F, 0.0F, 0.0F));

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

        tilt(flower, -Mth.sin(time * 0.07F) * 0.14F - bendX * 0.55F, -Mth.cos(time * 0.05F) * 0.1F - bendZ * 0.55F);

        for (int i = 0; i < 7; i++)
            stems[i].zRot += Mth.sin(time * 0.07F - (6 - i) * 0.3F) * 0.003F * (i + 1) + stemX * 0.05F;

        for (int i = 0; i < 3; i++)
            stems[i].xRot -= Mth.cos(time * 0.05F - 1.5F) * 0.01F + stemZ * 0.1F;

        scale(flower, be.getGrowth(partialTick));

        for (int i = 1; i <= 4; i++)
            scale(flower.getChild("outer_petal_" + i), be.getBloom(partialTick));

        leaf.xRot += Mth.sin(time * 0.05F + 2) * 0.04F + stemX * 0.08F;
        leaf.getChild("leaf_tip").xRot += Mth.sin(time * 0.05F + 1.2F) * 0.07F + stemX * 0.1F;
    }
}
