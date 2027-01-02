package com.wdiscute.apothecary.mutation;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.wdiscute.utils.EntryOrTag;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public record FlowerMutation(List<EntryOrTag<Block>> from, Block to, FlowerCondition conditions)
{
    public static final Codec<FlowerMutation> CODEC = RecordCodecBuilder.create(o -> o.group(
            EntryOrTag.listCodec(Registries.BLOCK).fieldOf("from").forGetter(FlowerMutation::from),
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("to").forGetter(FlowerMutation::to),
            FlowerCondition.CODEC.fieldOf("conditions").forGetter(FlowerMutation::conditions)
    ).apply(o, FlowerMutation::new));

    public boolean matches(ServerLevel sl, BlockPos pos, BlockState state, long hour)
    {
        if (state.is(to)) return false;
        if (!EntryOrTag.matchesAny(from, state.getBlockHolder(), BuiltInRegistries.BLOCK)) return false;

        return conditions.test(sl, pos, hour);
    }
}
