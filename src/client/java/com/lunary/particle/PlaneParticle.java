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
        this.maxAge = 100;

        setSpriteForAge(spriteProvider);
    }

    @Override
    public void buildGeometry(VertexConsumer vertexConsumer, Camera camera, float tickDelta) {
        Quaternionf quaternionf = new Quaternionf();

        float yaw = 0;
        float pitch = 90;
        float roll = 0;

        quaternionf.rotateX((float) Math.toRadians(yaw));
        quaternionf.rotateY((float) Math.toRadians(pitch));
        quaternionf.rotateZ((float) Math.toRadians(roll));

        Vec3d vec3d = camera.getPos();
        float x = (float)(MathHelper.lerp((double)tickDelta, this.prevPosX, this.x) - vec3d.getX());
        float y = (float)(MathHelper.lerp((double)tickDelta, this.prevPosY, this.y) - vec3d.getY());
        float z = (float)(MathHelper.lerp((double)tickDelta, this.prevPosZ, this.z) - vec3d.getZ());

        float j = this.getSize(tickDelta);
        float k = this.getMinU();
        float l = this.getMaxU();
        float m = this.getMinV();
        float n = this.getMaxV();
        int o = this.getBrightness(tickDelta);

        this.addVertex(vertexConsumer, quaternionf, x, y, z, 1.0F, -1.0F, j, l, n, o);
        this.addVertex(vertexConsumer, quaternionf, x, y, z, 1.0F, 1.0F, j, l, m, o);
        this.addVertex(vertexConsumer, quaternionf, x, y, z, -1.0F, 1.0F, j, k, m, o);
        this.addVertex(vertexConsumer, quaternionf, x, y, z, -1.0F, -1.0F, j, k, n, o);

        quaternionf.rotateY((float) Math.toRadians(180));
        this.addVertex(vertexConsumer, quaternionf, x, y, z, 1.0F, -1.0F, j, l, n, o);
        this.addVertex(vertexConsumer, quaternionf, x, y, z, 1.0F, 1.0F, j, l, m, o);
        this.addVertex(vertexConsumer, quaternionf, x, y, z, -1.0F, 1.0F, j, k, m, o);
        this.addVertex(vertexConsumer, quaternionf, x, y, z, -1.0F, -1.0F, j, k, n, o);
    }

    private void addVertex(VertexConsumer vertexConsumer, Quaternionf quaternionf, float f, float g, float h, float i, float j, float k, float l, float m, int n) {
        Vector3f vector3f = (new Vector3f(i, j, 0.0F)).rotate(quaternionf).mul(k).add(f, g, h);
        vertexConsumer.vertex(vector3f.x(), vector3f.y(), vector3f.z()).texture(l, m).color(this.red, this.green, this.blue, this.alpha).light(n);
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
