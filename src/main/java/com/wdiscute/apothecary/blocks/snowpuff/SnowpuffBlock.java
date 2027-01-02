package com.wdiscute.apothecary.blocks.snowpuff;

import com.mojang.serialization.MapCodec;
import com.wdiscute.apothecary.blocks.AbstractFlowerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class SnowpuffBlock extends AbstractFlowerBlock
{
    public SnowpuffBlock(Properties properties, int light, int[] particleColors)
    {
        super(properties, light, particleColors);
    }

    @Override
    protected MapCodec<? extends BushBlock> codec()
    {
        return simpleCodec(o -> new SnowpuffBlock(o, light, particleColors));
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state)
    {
        return new SnowpuffBlockEntity(pos, state);
    }
}
