package com.wdiscute.apothecary.datagen;

import com.wdiscute.apothecary.APTags;
import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.registry.APBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class DGAPBlocksTagsProvider extends BlockTagsProvider
{
    public DGAPBlocksTagsProvider(PackOutput output,
                                  CompletableFuture<HolderLookup.Provider> lookupProvider,
                                  @Nullable ExistingFileHelper existingFileHelper)
    {
        super(output, lookupProvider, Apothecary.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        //flowers
        tag(APTags.DUSKPLUMES).add(APBlocks.PURPLE_DUSKPLUME.get(), APBlocks.RED_DUSKPLUME.get(), APBlocks.BLUE_DUSKPLUME.get());
        tag(APTags.MOONBELLS).add(APBlocks.BLUE_MOONBELL.get(), APBlocks.YELLOW_MOONBELL.get(), APBlocks.PINK_MOONBELL.get());
        tag(APTags.SNOWPUFFS).add(APBlocks.WHITE_SNOWPUFF.get(), APBlocks.YELLOW_SNOWPUFF.get(), APBlocks.GRAY_SNOWPUFF.get());
    }
}
