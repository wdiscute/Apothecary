package com.wdiscute.apothecary.event;

import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.blocks.AbstractFlowerBlock;
import com.wdiscute.apothecary.blocks.duskplume.DuskplumeModel;
import com.wdiscute.apothecary.blocks.duskplume.DuskplumeRenderer;
import com.wdiscute.apothecary.blocks.moonbell.MoonbellModel;
import com.wdiscute.apothecary.blocks.moonbell.MoonbellRenderer;
import com.wdiscute.apothecary.blocks.snowpuff.SnowpuffModel;
import com.wdiscute.apothecary.blocks.snowpuff.SnowpuffRenderer;
import com.wdiscute.apothecary.particles.DuskplumePetalParticle;
import com.wdiscute.apothecary.particles.MoonbellGlowParticle;
import com.wdiscute.apothecary.particles.SnowpuffFluffParticle;
import com.wdiscute.apothecary.registry.APBlockEntities;
import com.wdiscute.apothecary.registry.APParticles;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.common.Tags;

@EventBusSubscriber(modid = Apothecary.MOD_ID, value = Dist.CLIENT)
public class APClientEvents
{
    //right click was let go since the last shear
    public static boolean useReleased = true;

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerBlockEntityRenderer(APBlockEntities.DUSKPLUME.get(), DuskplumeRenderer::new);
        event.registerBlockEntityRenderer(APBlockEntities.MOONBELL.get(), MoonbellRenderer::new);
        event.registerBlockEntityRenderer(APBlockEntities.SNOWPUFF.get(), SnowpuffRenderer::new);
    }

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        event.registerLayerDefinition(DuskplumeModel.LAYER_LOCATION, DuskplumeModel::createBodyLayer);
        event.registerLayerDefinition(MoonbellModel.LAYER_LOCATION, MoonbellModel::createBodyLayer);
        event.registerLayerDefinition(SnowpuffModel.LAYER_LOCATION, SnowpuffModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event)
    {
        event.registerSpriteSet(APParticles.DUSKPLUME_PETAL.get(), DuskplumePetalParticle.Provider::new);
        event.registerSpriteSet(APParticles.MOONBELL_GLOW.get(), MoonbellGlowParticle.Provider::new);
        event.registerSpriteSet(APParticles.SNOWPUFF_FLUFF.get(), SnowpuffFluffParticle.Provider::new);
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Pre event)
    {
        if (!Minecraft.getInstance().options.keyUse.isDown())
            useReleased = true;
    }

    //holding right click with shears only counts as one click on flowers
    @SubscribeEvent
    public static void onClickInput(InputEvent.InteractionKeyMappingTriggered event)
    {
        Minecraft mc = Minecraft.getInstance();
        if (!event.isUseItem()) return;
        if (!mc.player.getItemInHand(event.getHand()).is(Tags.Items.TOOLS_SHEAR)) return;
        if (!(mc.hitResult instanceof BlockHitResult hit)) return;
        if (!(mc.level.getBlockState(hit.getBlockPos()).getBlock() instanceof AbstractFlowerBlock)) return;

        if (useReleased)
        {
            useReleased = false;
            return;
        }

        event.setCanceled(true);
        event.setSwingHand(false);
    }
}
