package com.wdiscute.apothecary.registry;

import com.wdiscute.apothecary.Apothecary;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public interface APItems
{
    DeferredRegister.Items ITEMS = DeferredRegister.createItems(Apothecary.MOD_ID);

    static void register(IEventBus eventBus)
    {
        ITEMS.register(eventBus);
    }
}
