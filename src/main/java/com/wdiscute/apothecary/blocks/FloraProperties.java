package com.wdiscute.apothecary.blocks;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ExtraCodecs;

public record FloraProperties(int regrowHours)
{
    public static final Codec<FloraProperties> CODEC = RecordCodecBuilder.create(o -> o.group(
            ExtraCodecs.POSITIVE_INT.fieldOf("regrow_hours").forGetter(FloraProperties::regrowHours)
    ).apply(o, FloraProperties::new));
}
