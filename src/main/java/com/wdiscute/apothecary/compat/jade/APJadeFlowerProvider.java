package com.wdiscute.apothecary.compat.jade;

import com.wdiscute.apothecary.Apothecary;
import com.wdiscute.apothecary.blocks.AbstractFlowerBlockEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public class APJadeFlowerProvider implements IBlockComponentProvider
{
    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config)
    {
        if (!(accessor.getBlockEntity() instanceof AbstractFlowerBlockEntity be)) return;
        if (be.isGrown()) return;

        tooltip.add(Component.translatable("jade.apothecary.regrows_in", time(be.getHoursRemaining())));
    }

    private static MutableComponent time(int total)
    {
        int days = total / 24;
        int hours = total % 24;

        if (days == 0) return Component.translatable("jade.apothecary.hours", hours);
        if (hours == 0) return Component.translatable("jade.apothecary.days", days);
        return Component.translatable("jade.apothecary.days_hours", days, hours);
    }

    @Override
    public ResourceLocation getUid()
    {
        return Apothecary.rl("flower_regrowth");
    }
}
