package com.wdiscute.apothecary.blocks.snowpuff;

import com.wdiscute.apothecary.blocks.AbstractFlowerBlockEntity;
import com.wdiscute.apothecary.registry.APBlockEntities;
import com.wdiscute.apothecary.registry.APParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class SnowpuffBlockEntity extends AbstractFlowerBlockEntity
{
    public SnowpuffBlockEntity(BlockPos pos, BlockState state)
    {
        super(APBlockEntities.SNOWPUFF.get(), pos, state);
    }

    @Override
    public Vec3 getBloomOffset()
    {
        return new Vec3(0, 0.78, 0);
    }

    @Override
    public void spawnAmbientParticles()
    {
        if (level.random.nextInt(1000) != 0) return;

        //loose fluff around the puff
        Vec3 pos = getBloomPos();
        double x = pos.x + (level.random.nextDouble() - 0.5) * 0.55;
        double y = pos.y + (level.random.nextDouble() - 0.5) * 0.5;
        double z = pos.z + (level.random.nextDouble() - 0.5) * 0.55;
        level.addParticle(getParticle(APParticles.SNOWPUFF_FLUFF.get()), x, y, z, 0, 0, 0);
    }

    @Override
    public void spawnBurstParticles(int amount)
    {
        Vec3 pos = getBloomPos();
        for (int i = 0; i < amount; i++)
        {
            double x = pos.x + (level.random.nextDouble() - 0.5) * 0.45;
            double y = pos.y + (level.random.nextDouble() - 0.5) * 0.45;
            double z = pos.z + (level.random.nextDouble() - 0.5) * 0.45;
            level.addParticle(getParticle(APParticles.SNOWPUFF_FLUFF.get()), x, y, z, (x - pos.x) * 0.4, level.random.nextDouble() * 0.08, (z - pos.z) * 0.4);
        }
    }

    @Override
    public void playWiggleSound(ServerLevel sl)
    {
        sl.playSound(null, worldPosition, SoundEvents.SNOW_HIT, SoundSource.BLOCKS, 1.0F, 1.1F);
    }
}
