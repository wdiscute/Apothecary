package com.wdiscute.apothecary.datagen;

import com.wdiscute.apothecary.APTags;
import com.wdiscute.apothecary.mutation.FlowerCondition;
import com.wdiscute.apothecary.mutation.FlowerMutation;
import com.wdiscute.apothecary.registry.APDataEntries;
import com.wdiscute.utils.EntryOrTag;
import com.wdiscute.utils.datagen.DataEntryProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Blocks;

import java.util.List;

public class DGAPDataEntriesProvider
{
    public static void start(DataGenerator gen, PackOutput output)
    {
        gen.addProvider(true,
                new DataEntryProvider.MultiEntry<>(output, APDataEntries.FLOWER_MUTATIONS,
                        List.of(
                                //test mutation
                                new FlowerMutation(
                                        List.of(new EntryOrTag.Tag<>(APTags.MOONBELLS)),
                                        Blocks.BLUE_ORCHID,
                                        new FlowerCondition.Builder()
                                                .time(FlowerCondition.Time.NIGHT)
                                                .nearbyBlocks(List.of(new EntryOrTag.Tag<>(APTags.DUSKPLUMES)), 2)
                                                .chance(0.5f)
                                                .build())
                        )
                )
        );
    }
}
