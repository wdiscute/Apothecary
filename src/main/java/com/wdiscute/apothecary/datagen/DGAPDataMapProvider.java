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
                .add(APBlocks.PURPLE_DUSKPLUME, new FloraProperties(24), false)
                .add(APBlocks.RED_DUSKPLUME, new FloraProperties(24), false)
                .add(APBlocks.BLUE_DUSKPLUME, new FloraProperties(24), false)
                .add(APBlocks.BLUE_MOONBELL, new FloraProperties(24), false)
                .add(APBlocks.YELLOW_MOONBELL, new FloraProperties(24), false)
                .add(APBlocks.PINK_MOONBELL, new FloraProperties(24), false)
                .add(APBlocks.WHITE_SNOWPUFF, new FloraProperties(24), false)
                .add(APBlocks.YELLOW_SNOWPUFF, new FloraProperties(24), false)
                .add(APBlocks.GRAY_SNOWPUFF, new FloraProperties(24), false);
    }
}
