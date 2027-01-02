package com.wdiscute.apothecary;

import com.mojang.logging.LogUtils;
import com.wdiscute.apothecary.registry.*;
import com.wdiscute.utils.Utils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(Apothecary.MOD_ID)
public class Apothecary
{
    public static final String MOD_ID = "apothecary";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static ResourceLocation rl(String s)
    {
        return Utils.rl(Apothecary.MOD_ID, s);
    }

    public Apothecary(IEventBus modEventBus, ModContainer modContainer)
    {
        APCreativeModeTabs.register(modEventBus);
        APItems.register(modEventBus);
        APBlocks.register(modEventBus);
        APBlockEntities.register(modEventBus);
        APDataComponents.register(modEventBus);
        APSounds.register(modEventBus);
        APEntities.register(modEventBus);
        APParticles.register(modEventBus);
        APRecipes.register(modEventBus);
        APMenuTypes.register(modEventBus);
        APDataAttachments.register(modEventBus);
        APDataMaps.register(modEventBus);
        APDataEntries.register(modEventBus);
        APLootModifiers.register(modEventBus);
        APStats.register(modEventBus);
        APAttributes.register(modEventBus);
        APEffects.register(modEventBus);
        APPotions.register(modEventBus);
        APCriterionTriggers.register(modEventBus);
        APFeatures.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.CLIENT, APConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.SERVER, APConfig.SPEC_SERVER);
        modContainer.registerConfig(ModConfig.Type.COMMON, APConfig.SPEC_COMMON);
        Utils.registerConfigScreen(APColors.CONFIG_ACCENT);
    }

    @Mod(value = Apothecary.MOD_ID, dist = Dist.CLIENT)
    public static class Client
    {
        public Client(ModContainer modContainer)
        {

        }
    }
}
