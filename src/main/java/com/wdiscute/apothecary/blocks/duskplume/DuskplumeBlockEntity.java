package com.wdiscute.apothecary.blocks.duskplume;

import com.wdiscute.apothecary.blocks.AbstractFlowerBlockEntity;
import com.wdiscute.apothecary.registry.APBlockEntities;
import com.wdiscute.apothecary.registry.APParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class DuskplumeBlockEntity extends AbstractFlowerBlockEntity
{
    public DuskplumeBlockEntity(BlockPos pos, BlockState state)
    {
        super(APBlockEntities.DUSKPLUME.get(), pos, state);
    }

    @Override
    public Vec3 getBloomOffset()
    {
        return new Vec3(0, 1.05, 0);
    }

    @Override
    public void spawnAmbientParticles()
    {
        if (level.random.nextInt(800) != 0) return;

        //falls from anywhere on the spike
        Vec3 pos = getBloomPos();
        double x = pos.x + (level.random.nextDouble() - 0.5) * 0.3;
        double y = pos.y + (level.random.nextDouble() - 0.5) * 0.8;
        double z = pos.z + (level.random.nextDouble() - 0.5) * 0.3;
        level.addParticle(getParticle(APParticles.DUSKPLUME_PETAL.get()), x, y, z, 0, 0, 0);
    }

    @Override
    public void spawnBurstParticles(int amount)
    {
        Vec3 pos = getBloomPos();
        for (int i = 0; i < amount; i++)
        {
            double x = pos.x + (level.random.nextDouble() - 0.5) * 0.3;
            double y = pos.y + (level.random.nextDouble() - 0.5) * 0.7;
            double z = pos.z + (level.random.nextDouble() - 0.5) * 0.3;
            level.addParticle(getParticle(APParticles.DUSKPLUME_PETAL.get()), x, y, z, (x - pos.x) * 0.5, level.random.nextDouble() * 0.1, (z - pos.z) * 0.5);
        }
    }
}
