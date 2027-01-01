package com.wdiscute.apothecary.datagen;

import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.registry.APBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class DGAPBlockModelProvider extends BlockStateProvider
{
    public DGAPBlockModelProvider(PackOutput output, ExistingFileHelper existingFileHelper)
    {
        super(output, Apothecary.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels()
    {
        //placeholder particle
        simpleBlock(APBlocks.DUSKPLUME.get(), models().getBuilder("duskplume")
                .texture("particle", mcLoc("block/allium")));
        simpleBlock(APBlocks.MOONBELL.get(), models().getBuilder("moonbell")
                .texture("particle", mcLoc("block/blue_orchid")));
        simpleBlock(APBlocks.SNOWPUFF.get(), models().getBuilder("snowpuff")
                .texture("particle", mcLoc("block/white_tulip")));
    }
}
