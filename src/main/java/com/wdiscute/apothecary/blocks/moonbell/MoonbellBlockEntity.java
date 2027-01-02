package com.wdiscute.apothecary.blocks.moonbell;

import com.wdiscute.apothecary.blocks.AbstractFlowerBlockEntity;
import com.wdiscute.apothecary.registry.APBlockEntities;
import com.wdiscute.apothecary.registry.APParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class MoonbellBlockEntity extends AbstractFlowerBlockEntity
{
    public MoonbellBlockEntity(BlockPos pos, BlockState state)
    {
        super(APBlockEntities.MOONBELL.get(), pos, state);
    }

    @Override
    public Vec3 getBloomOffset()
    {
        return new Vec3(0.25, 0.75, 0);
    }

    @Override
    public void spawnAmbientParticles()
    {
        if (level.random.nextInt(600) != 0) return;

        //hangs under the bell
        Vec3 pos = getBloomPos();
        double x = pos.x + (level.random.nextDouble() - 0.5) * 0.5;
        double y = pos.y - 0.2 + (level.random.nextDouble() - 0.5) * 0.2;
        double z = pos.z + (level.random.nextDouble() - 0.5) * 0.5;
        level.addParticle(getParticle(APParticles.MOONBELL_GLOW.get()), x, y, z, 0, 0, 0);
    }

    @Override
    public void spawnBurstParticles(int amount)
    {
        Vec3 pos = getBloomPos();
        for (int i = 0; i < amount; i++)
        {
            double x = pos.x + (level.random.nextDouble() - 0.5) * 0.4;
            double y = pos.y + (level.random.nextDouble() - 0.5) * 0.4;
            double z = pos.z + (level.random.nextDouble() - 0.5) * 0.4;
            level.addParticle(getParticle(APParticles.MOONBELL_GLOW.get()), x, y, z, (x - pos.x) * 0.3, (y - pos.y) * 0.3, (z - pos.z) * 0.3);
        }
    }

    @Override
    public void playWiggleSound(ServerLevel sl)
    {
        super.playWiggleSound(sl);
        sl.playSound(null, worldPosition, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 0.4F, 1.2F);
    }

    @Override
    public void playHarvestSound(ServerLevel sl)
    {
        super.playHarvestSound(sl);
        sl.playSound(null, worldPosition, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 0.7F, 1.5F);
    }
}
