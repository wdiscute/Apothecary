package com.wdiscute.apothecary.registry;

import com.wdiscute.apothecary.Apothecary;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public interface APAttributes
{
    DeferredRegister<Attribute> REGISTRY =
            DeferredRegister.create(Registries.ATTRIBUTE, Apothecary.MOD_ID);

    private static Holder<Attribute> register(String name, double defaultVal, double min, double max)
    {
        return REGISTRY.register(name, () -> new RangedAttribute(name, defaultVal, min, max).setSyncable(true));
    }

    static void register(IEventBus eventBus)
    {
        REGISTRY.register(eventBus);
    }
}
