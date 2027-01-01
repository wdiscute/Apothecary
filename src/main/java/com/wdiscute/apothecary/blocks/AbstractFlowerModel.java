package com.wdiscute.apothecary.blocks;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;

public abstract class AbstractFlowerModel extends HierarchicalModel<Entity>
{
    public final ModelPart root;

    public AbstractFlowerModel(ModelPart root)
    {
        this.root = root;
    }

    public abstract void animateFlower(AbstractFlowerBlockEntity be, float partialTick);

    public void tilt(ModelPart part, float x, float z)
    {
        part.zRot += x;
        part.xRot -= z;
    }

    public void scale(ModelPart part, float scale)
    {
        part.xScale = scale;
        part.yScale = scale;
        part.zScale = scale;
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
    {

    }
}
