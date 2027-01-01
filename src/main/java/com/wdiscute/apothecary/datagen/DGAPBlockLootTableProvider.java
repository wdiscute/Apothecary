package com.wdiscute.apothecary.datagen;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static com.wdiscute.apothecary.registry.APBlocks.*;

public class DGAPBlockLootTableProvider extends BlockLootSubProvider
{
    protected DGAPBlockLootTableProvider(HolderLookup.Provider registries)
    {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate()
    {

    }

    @Override
    protected Iterable<Block> getKnownBlocks()
    {
        List<Block> list = new ArrayList<>();
        list.addAll(BLOCKS.getEntries().stream().map(Holder::value).toList());
        return list::iterator;
    }
}
