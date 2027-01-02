package com.wdiscute.apothecary.mutation;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.wdiscute.utils.EntryOrTag;
import com.wdiscute.utils.StringRepresentableAutoForEnums;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

import java.util.List;
import java.util.Optional;

public record FlowerCondition
        (
                Optional<List<ResourceKey<Level>>> dimensions,
                Optional<List<EntryOrTag<Biome>>> biomes,
                Optional<Weather> weather,
                Optional<Time> time,
                Optional<List<MoonPhase>> moonPhases,
                Optional<Integer> minY,
                Optional<Integer> maxY,
                Optional<Boolean> seesSky,
                Optional<List<EntryOrTag<Block>>> soil,
                Optional<List<EntryOrTag<Block>>> nearbyBlocks,
                int nearbyRadius,
                float chance
        )
{
    public static final Codec<FlowerCondition> CODEC = RecordCodecBuilder.create(o -> o.group(
            ResourceKey.codec(Registries.DIMENSION).listOf().optionalFieldOf("dimensions").forGetter(FlowerCondition::dimensions),
            EntryOrTag.listCodec(Registries.BIOME).optionalFieldOf("biomes").forGetter(FlowerCondition::biomes),
            StringRepresentable.fromEnum(Weather::values).optionalFieldOf("weather").forGetter(FlowerCondition::weather),
            StringRepresentable.fromEnum(Time::values).optionalFieldOf("time").forGetter(FlowerCondition::time),
            StringRepresentable.fromEnum(MoonPhase::values).listOf().optionalFieldOf("moon_phases").forGetter(FlowerCondition::moonPhases),
            Codec.INT.optionalFieldOf("min_y").forGetter(FlowerCondition::minY),
            Codec.INT.optionalFieldOf("max_y").forGetter(FlowerCondition::maxY),
            Codec.BOOL.optionalFieldOf("sees_sky").forGetter(FlowerCondition::seesSky),
            EntryOrTag.listCodec(Registries.BLOCK).optionalFieldOf("soil").forGetter(FlowerCondition::soil),
            EntryOrTag.listCodec(Registries.BLOCK).optionalFieldOf("nearby_blocks").forGetter(FlowerCondition::nearbyBlocks),
            Codec.INT.optionalFieldOf("nearby_radius", 2).forGetter(FlowerCondition::nearbyRadius),
            Codec.FLOAT.optionalFieldOf("chance", 1f).forGetter(FlowerCondition::chance)
    ).apply(o, FlowerCondition::new));

    //hour is the one being ticked, can be in the past
    public boolean test(ServerLevel sl, BlockPos pos, long hour)
    {
        //dimension
        if (dimensions.isPresent())
            if (!dimensions.get().contains(sl.dimension())) return false;

        //biome
        if (biomes.isPresent())
            if (!EntryOrTag.matchesAny(biomes.get(), sl.getBiome(pos), sl.registryAccess().registryOrThrow(Registries.BIOME))) return false;

        //weather
        if (weather.isPresent())
        {
            boolean matches = !sl.isRaining();
            if (weather.get().equals(Weather.RAIN))
                matches = sl.isRaining();
            else if (weather.get().equals(Weather.THUNDER))
                matches = sl.isThundering();

            if (!matches) return false;
        }

        //time of day, night starts at 13000
        if (time.isPresent())
        {
            boolean night = hour % 24 >= 13;
            if (time.get().equals(Time.NIGHT) != night) return false;
        }

        //moon phase
        if (moonPhases.isPresent())
            if (!moonPhases.get().contains(MoonPhase.values()[sl.dimensionType().moonPhase(hour * 1000)])) return false;

        //height
        if (minY.isPresent())
            if (pos.getY() < minY.get()) return false;
        if (maxY.isPresent())
            if (pos.getY() > maxY.get()) return false;

        //sky
        if (seesSky.isPresent())
            if (sl.canSeeSky(pos) != seesSky.get()) return false;

        //block below
        if (soil.isPresent())
            if (!EntryOrTag.matchesAny(soil.get(), sl.getBlockState(pos.below()).getBlockHolder(), BuiltInRegistries.BLOCK)) return false;

        //nearby blocks
        if (nearbyBlocks.isPresent())
        {
            boolean found = false;
            for (BlockPos bp : BlockPos.betweenClosed(pos.offset(-nearbyRadius, -nearbyRadius, -nearbyRadius), pos.offset(nearbyRadius, nearbyRadius, nearbyRadius)))
                if (!bp.equals(pos) && EntryOrTag.matchesAny(nearbyBlocks.get(), sl.getBlockState(bp).getBlockHolder(), BuiltInRegistries.BLOCK))
                    found = true;

            if (!found) return false;
        }

        //random chance, per hour
        return sl.random.nextFloat() < chance;
    }

    public enum Weather implements StringRepresentableAutoForEnums
    {
        CLEAR,
        RAIN,
        THUNDER
    }

    public enum Time implements StringRepresentableAutoForEnums
    {
        DAY,
        NIGHT
    }

    //same order as vanilla
    public enum MoonPhase implements StringRepresentableAutoForEnums
    {
        FULL_MOON,
        WANING_GIBBOUS,
        THIRD_QUARTER,
        WANING_CRESCENT,
        NEW_MOON,
        WAXING_CRESCENT,
        FIRST_QUARTER,
        WAXING_GIBBOUS
    }

    public static class Builder
    {
        Optional<List<ResourceKey<Level>>> dimensions = Optional.empty();
        Optional<List<EntryOrTag<Biome>>> biomes = Optional.empty();
        Optional<Weather> weather = Optional.empty();
        Optional<Time> time = Optional.empty();
        Optional<List<MoonPhase>> moonPhases = Optional.empty();
        Optional<Integer> minY = Optional.empty();
        Optional<Integer> maxY = Optional.empty();
        Optional<Boolean> seesSky = Optional.empty();
        Optional<List<EntryOrTag<Block>>> soil = Optional.empty();
        Optional<List<EntryOrTag<Block>>> nearbyBlocks = Optional.empty();
        int nearbyRadius = 2;
        float chance = 1;

        public Builder dimensions(List<ResourceKey<Level>> dimensions)
        {
            this.dimensions = Optional.of(dimensions);
            return this;
        }

        public Builder biomes(List<EntryOrTag<Biome>> biomes)
        {
            this.biomes = Optional.of(biomes);
            return this;
        }

        public Builder weather(Weather weather)
        {
            this.weather = Optional.of(weather);
            return this;
        }

        public Builder time(Time time)
        {
            this.time = Optional.of(time);
            return this;
        }

        public Builder moonPhases(List<MoonPhase> moonPhases)
        {
            this.moonPhases = Optional.of(moonPhases);
            return this;
        }

        public Builder minY(int minY)
        {
            this.minY = Optional.of(minY);
            return this;
        }

        public Builder maxY(int maxY)
        {
            this.maxY = Optional.of(maxY);
            return this;
        }

        public Builder seesSky(boolean seesSky)
        {
            this.seesSky = Optional.of(seesSky);
            return this;
        }

        public Builder soil(List<EntryOrTag<Block>> soil)
        {
            this.soil = Optional.of(soil);
            return this;
        }

        public Builder nearbyBlocks(List<EntryOrTag<Block>> nearbyBlocks, int nearbyRadius)
        {
            this.nearbyBlocks = Optional.of(nearbyBlocks);
            this.nearbyRadius = nearbyRadius;
            return this;
        }

        public Builder chance(float chance)
        {
            this.chance = chance;
            return this;
        }

        public FlowerCondition build()
        {
            return new FlowerCondition(dimensions, biomes, weather, time, moonPhases, minY, maxY, seesSky, soil, nearbyBlocks, nearbyRadius, chance);
        }
    }
}
