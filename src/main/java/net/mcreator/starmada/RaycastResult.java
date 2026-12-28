package net.mcreator.starmada;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class RaycastResult {

    public enum Type {
        BLOCK,
        ENTITY,
        MISS
    }

    public final Type type;
    public final Entity entity;
    public final BlockPos blockPos;
    public final BlockState blockState;
    public final Vec3 hitPosition;
    public final double distance;

    public RaycastResult(
        Type type,
        Entity entity,
        BlockPos blockPos,
        BlockState blockState,
        Vec3 hitPosition,
        double distance
    ) {
        this.type = type;
        this.entity = entity;
        this.blockPos = blockPos;
        this.blockState = blockState;
        this.hitPosition = hitPosition;
        this.distance = distance;
    }
}