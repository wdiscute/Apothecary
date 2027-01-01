package com.wdiscute.apothecary.datagen;

import com.wdiscute.apothecary.blocks.FloraProperties;
import com.wdiscute.apothecary.registry.APBlocks;
import com.wdiscute.apothecary.registry.APDataMaps;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;

import java.util.concurrent.CompletableFuture;

public class DGAPDataMapProvider extends DataMapProvider
{
    public DGAPDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider)
    {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider)
    {
        builder(APDataMaps.FLORA_PROPERTIES)
                .add(APBlocks.DUSKPLUME, new FloraProperties(24), false)
                .add(APBlocks.MOONBELL, new FloraProperties(24), false)
                .add(APBlocks.SNOWPUFF, new FloraProperties(24), false);
    }
}
