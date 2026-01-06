package com.lunary.particle;

import net.minecraft.client.particle.*;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class PlaneParticle extends Particle {
    private Sprite sprite;
    private float scale;

    protected PlaneParticle(ClientWorld world, double x, double y, double z, SpriteProvider spriteProvider) {
        super(world, x, y, z);
        this.alpha = 1;
        this.scale = 1F;
        this.maxAge = 1000;

        setSpriteForAge(spriteProvider);
    }

    @Override
    public void buildGeometry(VertexConsumer vertexConsumer, Camera camera, float tickDelta) {
        Vec3d camPos = camera.getPos();

        float x = (float)(MathHelper.lerp(tickDelta, prevPosX, this.x) - camPos.x);
        float y = (float)(MathHelper.lerp(tickDelta, prevPosY, this.y) - camPos.y);
        float z = (float)(MathHelper.lerp(tickDelta, prevPosZ, this.z) - camPos.z);

        float size = this.getSize(tickDelta);

        Quaternionf rotation = camera.getRotation();

        Vector3f[] corners = new Vector3f[] {
                new Vector3f(-1, -1, 0),
                new Vector3f(-1,  1, 0),
                new Vector3f( 1,  1, 0),
                new Vector3f( 1, -1, 0)
        };

        float u0 = getMinU();
        float u1 = getMaxU();
        float v0 = getMinV();
        float v1 = getMaxV();

        int light = getBrightness(tickDelta);

        addVertex(vertexConsumer, rotation, corners[0], x, y, z, size, u1, v1, light);
        addVertex(vertexConsumer, rotation, corners[1], x, y, z, size, u1, v0, light);
        addVertex(vertexConsumer, rotation, corners[2], x, y, z, size, u0, v0, light);
        addVertex(vertexConsumer, rotation, corners[3], x, y, z, size, u0, v1, light);
    }

    private void addVertex(
            VertexConsumer vc,
            Quaternionf rotation,
            Vector3f corner,
            float x, float y, float z,
            float size,
            float u, float v,
            int light
    ) {
        Vector3f pos = new Vector3f(corner)
                .rotate(rotation)
                .mul(size)
                .add(x, y, z);

        vc.vertex(pos.x(), pos.y(), pos.z())
                .texture(u, v)
                .color(red, green, blue, alpha)
                .light(light);
    }

    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }

    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    public void setSprite(SpriteProvider spriteProvider) {
        this.setSprite(spriteProvider.getSprite(this.random));
    }

    public void setSpriteForAge(SpriteProvider spriteProvider) {
        if (!this.dead) {
            this.setSprite(spriteProvider.getSprite(this.age, this.maxAge));
        }
    }

    private float getSize(float tickDelta) {
        return this.scale;
    }

    private float getMinU() {
        return sprite.getMinU();
    }

    private float getMaxU() {
        return sprite.getMaxU();
    }

    private float getMinV() {
        return sprite.getMinV();
    }

    private float getMaxV() {
        return sprite.getMaxV();
    }

    public static class Factory implements ParticleFactory<SimpleParticleType> {
        private final SpriteProvider spriteProvider;

        public Factory(SpriteProvider spriteProvider) {
            this.spriteProvider = spriteProvider;
        }

        public Particle createParticle(SimpleParticleType simpleParticleType, ClientWorld clientWorld, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
            return new PlaneParticle(clientWorld, x, y, z, spriteProvider);
        }
    }
}
