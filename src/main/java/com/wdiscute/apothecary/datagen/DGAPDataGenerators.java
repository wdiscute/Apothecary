package com.wdiscute.apothecary.datagen;

import com.wdiscute.apothecary.Apothecary;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = Apothecary.MOD_ID)
public class DGAPDataGenerators
{
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event)
    {
        DataGenerator gen = event.getGenerator();

        PackOutput output = gen.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        //block models
        gen.addProvider(event.includeServer(), new DGAPBlockModelProvider(output, existingFileHelper));

        //item models
        gen.addProvider(event.includeServer(), new DGAPItemModelProvider(output, existingFileHelper));

        //block tags
        BlockTagsProvider btp = new DGAPBlocksTagsProvider(output, lookupProvider, existingFileHelper);
        gen.addProvider(event.includeServer(), btp);

        //item tags
        ItemTagsProvider itp = new DGAPItemsTagsProvider(output, lookupProvider, btp.contentsGetter(), existingFileHelper);
        gen.addProvider(event.includeServer(), itp);

        //loot table
        gen.addProvider(event.includeServer(), new LootTableProvider(output, Collections.emptySet(),
                List.of(
                        new LootTableProvider.SubProviderEntry(DGAPBlockLootTableProvider::new, LootContextParamSets.BLOCK)
                ), lookupProvider));

        //data maps
        gen.addProvider(event.includeServer(), new DGAPDataMapProvider(output, lookupProvider));

        //data entries
        DGAPDataEntriesProvider.start(gen, output);

        //recipes
        gen.addProvider(event.includeServer(), new DGAPRecipeProvider(output, lookupProvider));
    }
}
