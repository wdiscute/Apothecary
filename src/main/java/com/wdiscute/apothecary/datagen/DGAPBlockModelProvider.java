package com.wdiscute.apothecary.datagen;

import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.registry.APBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class DGAPBlockModelProvider extends BlockStateProvider
{
    public DGAPBlockModelProvider(PackOutput output, ExistingFileHelper existingFileHelper)
    {
        super(output, Apothecary.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels()
    {
        //placeholder particles
        flower(APBlocks.PURPLE_DUSKPLUME, "allium");
        flower(APBlocks.RED_DUSKPLUME, "poppy");
        flower(APBlocks.BLUE_DUSKPLUME, "cornflower");
        flower(APBlocks.BLUE_MOONBELL, "blue_orchid");
        flower(APBlocks.YELLOW_MOONBELL, "orange_tulip");
        flower(APBlocks.PINK_MOONBELL, "pink_tulip");
        flower(APBlocks.WHITE_SNOWPUFF, "white_tulip");
        flower(APBlocks.YELLOW_SNOWPUFF, "dandelion");
        flower(APBlocks.GRAY_SNOWPUFF, "azure_bluet");
    }

    private void flower(DeferredBlock<?> block, String particle)
    {
        simpleBlock(block.get(), models().getBuilder(block.getId().getPath())
                .texture("particle", mcLoc("block/" + particle)));
    }
}
