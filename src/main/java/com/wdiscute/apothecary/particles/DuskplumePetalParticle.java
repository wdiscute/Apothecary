package com.wdiscute.apothecary.particles;

import com.wdiscute.apothecary.APColors;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;

public class DuskplumePetalParticle extends TextureSheetParticle
{
    float offset;

    public DuskplumePetalParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, SpriteSet sprites)
    {
        super(level, x, y, z);
        this.xd = xSpeed;
        this.yd = ySpeed;
        this.zd = zSpeed;
        this.offset = random.nextFloat() * 6;
        this.friction = 0.92F;
        this.gravity = 0.08F;
        this.quadSize = 0.02F + random.nextFloat() * 0.015F;
        this.lifetime = 50 + random.nextInt(30);

        int color = APColors.DUSKPLUME_PETALS[random.nextInt(APColors.DUSKPLUME_PETALS.length)];
        setColor(FastColor.ARGB32.red(color) / 255F, FastColor.ARGB32.green(color) / 255F, FastColor.ARGB32.blue(color) / 255F);
        pickSprite(sprites);
    }

    @Override
    public void tick()
    {
        super.tick();

        //flutters side to side
        if (!onGround)
        {
            xd += Mth.sin(age * 0.35F + offset) * 0.003F;
            zd += Mth.cos(age * 0.3F + offset) * 0.003F;
        }

        //fades out
        alpha = Mth.clamp((lifetime - age) / 12F, 0, 1);
    }

    @Override
    public ParticleRenderType getRenderType()
    {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType>
    {
        SpriteSet sprites;

        public Provider(SpriteSet sprites)
        {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed)
        {
            return new DuskplumePetalParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, sprites);
        }
    }
}
