package com.wdiscute.apothecary.registry;

import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.mutation.FlowerMutation;
import com.wdiscute.utils.DataEntry;
import net.neoforged.bus.api.IEventBus;

public interface APDataEntries
{
    //rolled every hour by growing flowers
    DataEntry.MultiEntry<FlowerMutation> FLOWER_MUTATIONS = DataEntry.MultiEntry.register(Apothecary.rl("flower_mutations"),
            FlowerMutation.CODEC);

    static void register(IEventBus eventBus)
    {

    }
}
