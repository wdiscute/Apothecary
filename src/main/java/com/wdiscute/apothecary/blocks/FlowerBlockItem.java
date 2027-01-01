package com.wdiscute.apothecary.blocks;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;

public class FlowerBlockItem extends BlockItem
{
    public FlowerBlockItem(Block block, Properties properties)
    {
        super(block, properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context)
    {
        //only places in creative
        if (context.getPlayer() == null) return InteractionResult.PASS;
        if (!context.getPlayer().hasInfiniteMaterials()) return InteractionResult.PASS;

        return super.useOn(context);
    }
}
