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
        FancyTabSections.registerCreativeModeTab(eventBus, apothecary, () -> new ItemStack(APBlocks.BLUE_MOONBELL.get()));

        //flowers
        FancyTabSections.addSection(apothecary,
                new SectionColored(Apothecary.rl("flowers"))
                        .setBannerColor(0xff50692c)

                        .add(APBlocks.PURPLE_DUSKPLUME)
                        .add(APBlocks.RED_DUSKPLUME)
                        .add(APBlocks.BLUE_DUSKPLUME)
                        .add(APBlocks.BLUE_MOONBELL)
                        .add(APBlocks.YELLOW_MOONBELL)
                        .add(APBlocks.PINK_MOONBELL)
                        .add(APBlocks.WHITE_SNOWPUFF)
                        .add(APBlocks.YELLOW_SNOWPUFF)
                        .add(APBlocks.GRAY_SNOWPUFF)
        );
    }
}
