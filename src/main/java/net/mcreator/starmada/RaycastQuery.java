
package net.mcreator.starmada.procedures;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.block.state.BlockState;
import net.mcreator.starmada.RaycastResult;

public class RaycastQuery {

    public static RaycastResult execute(Entity entity) {

        if (entity == null) {
            return new RaycastResult(
                RaycastResult.Type.MISS,
                null, null, null,
                Vec3.ZERO, 0
            );
        }

        Vec3 start = entity.getEyePosition(1f);
        Vec3 direction = entity.getViewVector(1f);
        Vec3 end = start.add(direction.scale(50));

        BlockHitResult blockHit = entity.level().clip(new ClipContext(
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
            target -> target.isAlive()
                && target.isPickable()
                && target != entity,
            2500.0
        );

        RaycastResult result;

        if (entityHit != null &&
            start.distanceTo(entityHit.getLocation()) < blockDistance) {

            Vec3 hit = entityHit.getLocation();

            result = new RaycastResult(
                RaycastResult.Type.ENTITY,
                entityHit.getEntity(),
                null, null,
                hit,
                start.distanceTo(hit)
            );

        } else if (blockHit.getType() == HitResult.Type.BLOCK) {

            Vec3 hit = blockHit.getLocation();
            BlockPos pos = blockHit.getBlockPos();

            result = new RaycastResult(
                RaycastResult.Type.BLOCK,
                null,
                pos,
                entity.level().getBlockState(pos),
                hit,
                start.distanceTo(hit)
            );

        } else {

            result = new RaycastResult(
                RaycastResult.Type.MISS,
                null, null, null,
                end, 50.0
            );
        }

        for (double i = 0; i < result.distance; i += 0.15) {
            Vec3 particlePos = start.add(direction.scale(i));

            entity.level().addParticle(
                ParticleTypes.END_ROD,
                particlePos.x,
                particlePos.y,
                particlePos.z,
                0, 0, 0
            );
        } //oarticle thing

        return result;
    }
}
