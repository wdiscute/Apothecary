package com.wdiscute.apothecary.registry;

import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.blocks.FloraProperties;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.datamaps.DataMapType;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;

public interface APDataMaps
{
    DataMapType<Block, FloraProperties> FLORA_PROPERTIES = DataMapType.builder(
                    Apothecary.rl("flora_properties"), Registries.BLOCK, FloraProperties.CODEC)
            .synced(FloraProperties.CODEC, false)
            .build();

    static void register(IEventBus eventBus)
    {
        eventBus.addListener(RegisterDataMapTypesEvent.class, event -> event.register(FLORA_PROPERTIES));
    }
}
