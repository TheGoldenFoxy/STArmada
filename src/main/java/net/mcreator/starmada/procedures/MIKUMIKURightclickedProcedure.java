
package net.mcreator.starmada.procedures;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;

public class MIKUMIKURightclickedProcedure {

    public static Vec3 execute(Entity entity) {
        if (entity == null)
            return Vec3.ZERO;

        Vec3 start = entity.getEyePosition(1f);
        Vec3 direction = entity.getViewVector(1f);
        Vec3 end = start.add(direction.scale(50));

        HitResult blockHit = entity.level().clip(new ClipContext(
            start,
            end,
            ClipContext.Block.OUTLINE,
            ClipContext.Fluid.NONE,
            entity
        ));

        double blockDistance = start.distanceTo(blockHit.getLocation());

        AABB searchBox = entity.getBoundingBox()
            .expandTowards(direction.scale(50))
            .inflate(1.0);

        EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(
            entity,
            start,
            end,
            searchBox,
            target -> target.isAlive() && target != entity,
            2500.0
        );

        Vec3 hit = blockHit.getLocation();

        if (entityHit != null) {
            double entityDistance = start.distanceTo(entityHit.getLocation());

            if (entityDistance < blockDistance) {
                hit = entityHit.getLocation();

                Entity hitEntity = entityHit.getEntity();
            }
        }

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
