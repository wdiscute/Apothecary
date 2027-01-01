package com.wdiscute.apothecary.particles;

import com.wdiscute.apothecary.APColors;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;

public class MoonbellGlowParticle extends TextureSheetParticle
{
    float offset;

    public MoonbellGlowParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, SpriteSet sprites)
    {
        super(level, x, y, z);
        this.xd = xSpeed;
        this.yd = ySpeed;
        this.zd = zSpeed;
        this.offset = random.nextFloat() * 6;
        this.friction = 0.9F;
        this.gravity = 0;
        this.hasPhysics = false;
        this.quadSize = 0.01F + random.nextFloat() * 0.015F;
        this.lifetime = 50 + random.nextInt(40);
        this.alpha = 0;

        int color = APColors.MOONBELL_GLOWS[random.nextInt(APColors.MOONBELL_GLOWS.length)];
        setColor(FastColor.ARGB32.red(color) / 255F, FastColor.ARGB32.green(color) / 255F, FastColor.ARGB32.blue(color) / 255F);
        pickSprite(sprites);
    }

    @Override
    public void tick()
    {
        super.tick();

        //drifts slowly downwards
        xd += Mth.sin(age * 0.1F + offset) * 0.0006F;
        yd -= 0.0008F;
        zd += Mth.cos(age * 0.08F + offset) * 0.0006F;

        //fades in and out
        alpha = Mth.sin(Mth.PI * Math.min((float) age / lifetime, 1));
    }

    @Override
    protected int getLightColor(float partialTick)
    {
        return LightTexture.FULL_BRIGHT;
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
            return new MoonbellGlowParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, sprites);
        }
    }
}
