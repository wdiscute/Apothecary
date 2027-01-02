package com.wdiscute.apothecary;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public interface APTags
{
    //every variation of a flower
    TagKey<Block> DUSKPLUMES = createBlock("duskplumes");
    TagKey<Block> MOONBELLS = createBlock("moonbells");
    TagKey<Block> SNOWPUFFS = createBlock("snowpuffs");

    static TagKey<Block> createBlock(String name)
    {
        return BlockTags.create(Apothecary.rl(name));
    }
}
