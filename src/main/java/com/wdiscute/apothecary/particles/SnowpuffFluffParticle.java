package com.wdiscute.apothecary.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.util.Mth;

public class SnowpuffFluffParticle extends TextureSheetParticle
{
    float offset;

    public SnowpuffFluffParticle(ColorParticleOption option, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, SpriteSet sprites)
    {
        super(level, x, y, z);
        this.xd = xSpeed;
        this.yd = ySpeed;
        this.zd = zSpeed;
        this.offset = random.nextFloat() * 6;
        this.friction = 0.88F;
        this.gravity = 0.03F;
        this.quadSize = 0.03F + random.nextFloat() * 0.015F;
        this.lifetime = 70 + random.nextInt(40);

        setColor(option.getRed(), option.getGreen(), option.getBlue());
        pickSprite(sprites);
    }

    @Override
    public void tick()
    {
        super.tick();

        //sways wide and slow
        if (!onGround)
        {
            xd += Mth.sin(age * 0.12F + offset) * 0.003F;
            zd += Mth.cos(age * 0.1F + offset) * 0.003F;
        }

        //fades out
        alpha = Mth.clamp((lifetime - age) / 20F, 0, 1);
    }

    @Override
    public ParticleRenderType getRenderType()
    {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static class Provider implements ParticleProvider<ColorParticleOption>
    {
        SpriteSet sprites;

        public Provider(SpriteSet sprites)
        {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(ColorParticleOption option, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed)
        {
            return new SnowpuffFluffParticle(option, level, x, y, z, xSpeed, ySpeed, zSpeed, sprites);
        }
    }
}
