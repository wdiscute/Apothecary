package com.wdiscute.apothecary.registry;

import com.wdiscute.apothecary.Apothecary;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public interface APPotions
{
    DeferredRegister<Potion> REGISTRY =
            DeferredRegister.create(Registries.POTION, Apothecary.MOD_ID);

    static void register(IEventBus eventBus)
    {
        REGISTRY.register(eventBus);
    }
}
