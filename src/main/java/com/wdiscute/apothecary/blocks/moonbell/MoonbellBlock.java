package com.wdiscute.apothecary.blocks.moonbell;

import com.mojang.serialization.MapCodec;
import com.wdiscute.apothecary.blocks.AbstractFlowerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class MoonbellBlock extends AbstractFlowerBlock
{
    public MoonbellBlock(Properties properties, int light, int[] particleColors)
    {
        super(properties, light, particleColors);
    }

    @Override
    protected MapCodec<? extends BushBlock> codec()
    {
        return simpleCodec(o -> new MoonbellBlock(o, light, particleColors));
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state)
    {
        return new MoonbellBlockEntity(pos, state);
    }
}
