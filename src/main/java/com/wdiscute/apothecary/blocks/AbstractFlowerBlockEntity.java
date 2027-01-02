package com.wdiscute.apothecary.blocks;

import com.mojang.serialization.Codec;
import com.wdiscute.apothecary.mutation.FlowerMutation;
import com.wdiscute.apothecary.registry.APDataEntries;
import com.wdiscute.apothecary.registry.APDataMaps;
import com.wdiscute.utils.TickableBlockEntity;
import com.wdiscute.utils.ValueHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractFlowerBlockEntity extends BlockEntity implements TickableBlockEntity
{
    //block events
    public static final int WIGGLE = 0;
    public static final int HARVEST = 1;
    public static final int REGROWN = 2;
    public static final int MUTATED = 3;

    //ticks the wiggle lasts
    public static final int WIGGLE_TICKS = 15;

    //regrowth, 0 is just cut and 1 is grown
    public double progress = 0;
    public long lastTickHour = -1;

    //ticks left to click a second time
    public int shearTicks = 0;

    //client only
    public int age = 0;
    public int wiggle = 0;

    //bloom size
    public float growth = 0;
    public float oldGrowth = 0;
    public float growthSpeed = 0;

    //bloom tilt, x is sideways and z is forwards
    public float bendX = 0;
    public float bendZ = 0;
    public float oldBendX = 0;
    public float oldBendZ = 0;
    public float bendSpeedX = 0;
    public float bendSpeedZ = 0;

    //stem tilt, follows the bloom
    public float stemX = 0;
    public float stemZ = 0;
    public float oldStemX = 0;
    public float oldStemZ = 0;

    public AbstractFlowerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state)
    {
        super(type, pos, state);
    }

    //center of the bloom from the bottom center of the block, facing south
    public abstract Vec3 getBloomOffset();

    public abstract void spawnAmbientParticles();

    public abstract void spawnBurstParticles(int amount);

    //random color of this variation
    public ColorParticleOption getParticle(ParticleType<ColorParticleOption> type)
    {
        int[] colors = ((AbstractFlowerBlock) getBlockState().getBlock()).particleColors;
        return ColorParticleOption.create(type, colors[level.random.nextInt(colors.length)]);
    }

    public FloraProperties getFloraProperties()
    {
        FloraProperties properties = getBlockState().getBlockHolder().getData(APDataMaps.FLORA_PROPERTIES);

        //default for flowers missing from the data map
        if (properties == null) return new FloraProperties(24);
        return properties;
    }

    //hours a full regrow takes with the current conditions
    public int getRegrowHours()
    {
        return getFloraProperties().regrowHours();
    }

    //hours left if the conditions stay the same
    public int getHoursRemaining()
    {
        //ignores rounding errors
        return Mth.ceil((1 - progress) * getRegrowHours() - 0.01);
    }

    public void playWiggleSound(ServerLevel sl)
    {
        sl.playSound(null, worldPosition, SoundEvents.AZALEA_LEAVES_HIT, SoundSource.BLOCKS, 1.0F, 1.0F);
    }

    public void playHarvestSound(ServerLevel sl)
    {
        sl.playSound(null, worldPosition, SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.0F, 1.2F);
        sl.playSound(null, worldPosition, SoundEvents.CHICKEN_EGG, SoundSource.BLOCKS, 0.5F, 1.4F);
    }

    public boolean isGrown()
    {
        return getBlockState().getValue(AbstractFlowerBlock.GROWN);
    }

    public Vec3 getBloomPos()
    {
        Vec3 offset = getBloomOffset();
        float angle = (float) Math.toRadians(getBlockState().getValue(AbstractFlowerBlock.FACING).toYRot());
        return Vec3.atBottomCenterOf(worldPosition).add(offset.yRot(-angle));
    }

    public void shear(ServerLevel sl, Player player, ItemStack stack, InteractionHand hand)
    {
        //first click
        if (shearTicks <= 0)
        {
            shearTicks = 60;
            playWiggleSound(sl);
            sl.blockEvent(worldPosition, getBlockState().getBlock(), WIGGLE, 0);
            return;
        }

        //second click
        shearTicks = 0;
        progress = 0;
        lastTickHour = sl.getDayTime() / 1000;
        sl.setBlockAndUpdate(worldPosition, getBlockState().setValue(AbstractFlowerBlock.GROWN, false));
        sync();

        Vec3 pos = getBloomPos();
        ItemEntity item = new ItemEntity(sl, pos.x, pos.y, pos.z, new ItemStack(getBlockState().getBlock()));
        item.setDefaultPickUpDelay();
        sl.addFreshEntity(item);

        stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
        playHarvestSound(sl);
        sl.blockEvent(worldPosition, getBlockState().getBlock(), HARVEST, 0);
    }

    @Override
    public void tickServer(ServerLevel level, BlockPos pos, BlockState state)
    {
        if (shearTicks > 0)
            shearTicks--;

        if (isGrown()) return;

        long hour = level.getDayTime() / 1000;

        //time was set back
        if (lastTickHour > hour)
            lastTickHour = hour;

        if (lastTickHour < hour)
            hourlyTick(level, hour);
    }

    //adds one to last tick hour, hours missed while unloaded or sleeping are all ticked
    public void hourlyTick(ServerLevel sl, long hour)
    {
        if (lastTickHour == -1)
            lastTickHour = hour;
        else
            lastTickHour++;

        if (!tryMutate(sl))
            grow(sl);
    }

    //rolls every mutation that fits, true if one happened
    public boolean tryMutate(ServerLevel sl)
    {
        List<FlowerMutation> mutations = new ArrayList<>();
        for (FlowerMutation mutation : APDataEntries.FLOWER_MUTATIONS.get())
        {
            if (mutation.matches(sl, worldPosition, getBlockState(), lastTickHour))
                mutations.add(mutation);
        }

        if (mutations.isEmpty()) return false;

        mutate(sl, mutations.get(sl.random.nextInt(mutations.size())).to());
        return true;
    }

    public void mutate(ServerLevel sl, Block block)
    {
        BlockState state = block.defaultBlockState();
        if (block instanceof AbstractFlowerBlock)
        {
            state = state.setValue(AbstractFlowerBlock.FACING, getBlockState().getValue(AbstractFlowerBlock.FACING));
            state = state.setValue(AbstractFlowerBlock.GROWN, getBlockState().getValue(AbstractFlowerBlock.GROWN));
        }

        sl.setBlockAndUpdate(worldPosition, state);
        sl.playSound(null, worldPosition, SoundEvents.CHORUS_FLOWER_GROW, SoundSource.BLOCKS, 0.5F, 1.4F);

        if (sl.getBlockEntity(worldPosition) instanceof AbstractFlowerBlockEntity be)
        {
            //keeps growing from where this one was
            be.progress = progress;
            be.lastTickHour = lastTickHour;
            sl.blockEvent(worldPosition, block, MUTATED, 0);
            be.grow(sl);
        }
        else
        {
            Vec3 pos = getBloomPos();
            sl.sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.x, pos.y, pos.z, 10, 0.2, 0.2, 0.2, 0);
        }
    }

    //one hour of growth
    public void grow(ServerLevel sl)
    {
        if (isGrown()) return;

        progress += 1.0 / getRegrowHours();

        if (getHoursRemaining() <= 0)
        {
            progress = 1;
            sl.setBlockAndUpdate(worldPosition, getBlockState().setValue(AbstractFlowerBlock.GROWN, true));
            sl.blockEvent(worldPosition, getBlockState().getBlock(), REGROWN, 0);
        }

        sync();
    }

    @Override
    public void tickClient(Level level, BlockPos pos, BlockState state)
    {
        //starts at the right size
        if (age == 0)
            growth = getTargetGrowth();

        age++;
        if (wiggle > 0)
            wiggle--;

        tickGrowth();
        tickPush();

        if (isGrown())
            spawnAmbientParticles();
    }

    public float getTargetGrowth()
    {
        if (isGrown()) return 1;

        //up to 75% while growing
        return 0.75F * (float) Mth.clamp(progress, 0, 1);
    }

    public void tickGrowth()
    {
        oldGrowth = growth;
        growthSpeed = (growthSpeed + (getTargetGrowth() - growth) * 0.2F) * 0.75F;
        growth = Math.max(growth + growthSpeed, 0);
    }

    public void tickPush()
    {
        float pushX = 0;
        float pushZ = 0;

        //leans away from entities walking through
        for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, new AABB(worldPosition).inflate(0.2), o -> !o.isSpectator()))
        {
            double x = worldPosition.getX() + 0.5 - entity.getX();
            double z = worldPosition.getZ() + 0.5 - entity.getZ();
            double distance = Math.sqrt(x * x + z * z);
            if (distance > 0.01)
            {
                double strength = Math.max(1 - distance, 0);
                pushX += (float) (x / distance * strength);
                pushZ += (float) (z / distance * strength);
            }
        }

        //rocks away from players hitting it
        for (Player player : level.players())
        {
            if (isHitting(player))
            {
                double x = worldPosition.getX() + 0.5 - player.getX();
                double z = worldPosition.getZ() + 0.5 - player.getZ();
                double distance = Math.max(Math.sqrt(x * x + z * z), 0.01);
                double strength = 0.4 + Mth.sin(age * 0.5F) * 0.4;
                pushX += (float) (x / distance * strength);
                pushZ += (float) (z / distance * strength);
            }
        }

        //turn with the flower
        float angle = (float) Math.toRadians(getBlockState().getValue(AbstractFlowerBlock.FACING).toYRot());
        float targetX = -(pushX * Mth.cos(angle) + pushZ * Mth.sin(angle));
        float targetZ = pushZ * Mth.cos(angle) - pushX * Mth.sin(angle);
        tickBend(Mth.clamp(targetX, -1, 1), Mth.clamp(targetZ, -1, 1));
    }

    public boolean isHitting(Player player)
    {
        if (!player.swinging) return false;
        if (wiggle > 0) return false;
        if (!player.blockPosition().closerThan(worldPosition, 10)) return false;

        return player.pick(player.blockInteractionRange(), 1, false) instanceof BlockHitResult hit && hit.getBlockPos().equals(worldPosition);
    }

    public void tickBend(float targetX, float targetZ)
    {
        oldBendX = bendX;
        oldBendZ = bendZ;
        bendSpeedX = (bendSpeedX + (targetX - bendX) * 0.15F) * 0.85F;
        bendSpeedZ = (bendSpeedZ + (targetZ - bendZ) * 0.15F) * 0.85F;
        bendX += bendSpeedX;
        bendZ += bendSpeedZ;

        oldStemX = stemX;
        oldStemZ = stemZ;
        stemX += (bendX - stemX) * 0.3F;
        stemZ += (bendZ - stemZ) * 0.3F;
    }

    @Override
    public boolean triggerEvent(int id, int param)
    {
        if (!level.isClientSide) return true;

        if (id == WIGGLE)
        {
            wiggle = WIGGLE_TICKS;
            spawnBurstParticles(6);
        }

        if (id == HARVEST)
        {
            //bloom is gone, stem springs back
            growth = 0;
            oldGrowth = 0;
            growthSpeed = 0;
            bendSpeedX = level.random.nextBoolean() ? 0.5F : -0.5F;
            bendSpeedZ = level.random.nextFloat() * 0.6F - 0.3F;
            spawnBurstParticles(30);
        }

        if (id == REGROWN)
            spawnBurstParticles(15);

        if (id == MUTATED)
            spawnBurstParticles(15);

        return true;
    }

    //offset by position
    public float getAnimationTime(float partialTick)
    {
        return age + partialTick + Math.floorMod(worldPosition.asLong() * 31L, 1000L);
    }

    public float getGrowth(float partialTick)
    {
        if (age == 0) return getTargetGrowth();
        return Mth.lerp(partialTick, oldGrowth, growth);
    }

    //0 while growing, goes up to 1 when ready
    public float getBloom(float partialTick)
    {
        return Mth.clamp((getGrowth(partialTick) - 0.75F) * 4, 0, 1);
    }

    public float getWiggle(float partialTick)
    {
        if (wiggle <= 0) return 0;

        //fast shake that fades out
        float left = Math.max(wiggle - partialTick, 0);
        return Mth.sin((WIGGLE_TICKS - left) * 1.3F) * left / WIGGLE_TICKS;
    }

    public float getBendX(float partialTick)
    {
        return Mth.lerp(partialTick, oldBendX, bendX) + getWiggle(partialTick);
    }

    public float getBendZ(float partialTick)
    {
        return Mth.lerp(partialTick, oldBendZ, bendZ);
    }

    public float getStemX(float partialTick)
    {
        return Mth.lerp(partialTick, oldStemX, stemX) + getWiggle(partialTick) * 0.4F;
    }

    public float getStemZ(float partialTick)
    {
        return Mth.lerp(partialTick, oldStemZ, stemZ);
    }

    public void sync()
    {
        setChanged();
        if (level != null)
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_ALL);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket()
    {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries)
    {
        return saveWithoutMetadata(registries);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries)
    {
        super.saveAdditional(tag, registries);
        ValueHelper.store("progress", Codec.DOUBLE, progress, tag);
        ValueHelper.store("last_tick_hour", Codec.LONG, lastTickHour, tag);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries)
    {
        super.loadAdditional(tag, registries);
        progress = ValueHelper.read("progress", Codec.DOUBLE, tag).orElse(0.0);
        lastTickHour = ValueHelper.read("last_tick_hour", Codec.LONG, tag).orElse(-1L);
    }
}
