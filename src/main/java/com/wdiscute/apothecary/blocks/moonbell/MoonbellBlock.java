package com.wdiscute.apothecary.blocks.moonbell;

import com.mojang.serialization.MapCodec;
import com.wdiscute.apothecary.blocks.AbstractFlowerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class MoonbellBlock extends AbstractFlowerBlock
{
    public MoonbellBlock(Properties properties)
    {
        super(properties.lightLevel(o -> o.getValue(GROWN) ? 10 : 0));
    }

    @Override
    protected MapCodec<? extends BushBlock> codec()
    {
        return simpleCodec(MoonbellBlock::new);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state)
    {
        return new MoonbellBlockEntity(pos, state);
    }
}
