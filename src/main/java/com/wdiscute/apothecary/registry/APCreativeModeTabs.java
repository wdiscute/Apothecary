package com.wdiscute.apothecary.registry;

import com.wdiscute.apothecary.Apothecary;
import net.mcexpanded.fancytabsections.FancyTabSections;
import net.mcexpanded.fancytabsections.Section.SectionColored;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;

public interface APCreativeModeTabs
{
    static void register(IEventBus eventBus)
    {
        //register creative mode tab
        ResourceLocation apothecary = Apothecary.rl("apothecary");
        FancyTabSections.registerCreativeModeTab(eventBus, apothecary, () -> new ItemStack(APBlocks.MOONBELL.get()));

        //flowers
        FancyTabSections.addSection(apothecary,
                new SectionColored(Apothecary.rl("flowers"))
                        .setBannerColor(0xff50692c)

                        .add(APBlocks.DUSKPLUME)
                        .add(APBlocks.MOONBELL)
                        .add(APBlocks.SNOWPUFF)
        );
    }
}
