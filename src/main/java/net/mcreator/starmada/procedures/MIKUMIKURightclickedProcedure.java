package net.mcreator.starmada.procedures;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.entity.Entity;

public class MIKUMIKURightclickedProcedure {

    public static Vec3 execute(Entity entity) {
        if (entity == null)
            return Vec3.ZERO;

        Vec3 start = entity.getEyePosition(1f);
        Vec3 direction = entity.getViewVector(1f);
        Vec3 end = start.add(direction.scale(50));

        Vec3 hit = entity.level().clip(new ClipContext(
            start,
            end,
            ClipContext.Block.OUTLINE,
            ClipContext.Fluid.NONE,
            entity
        )).getLocation();

        double distance = start.distanceTo(hit);

        for (double i = 0; i < distance; i += 0.15) {
            Vec3 particlePos = start.add(direction.scale(i));

            entity.level().addParticle(
                ParticleTypes.END_ROD,
                particlePos.x,
                particlePos.y,
                particlePos.z,
                0, 0, 0
            );
        }

        return hit;
    }
}