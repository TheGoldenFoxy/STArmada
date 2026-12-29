package net.mcreator.starmada_custom.equipment;

import java.util.Set;
import net.minecraft.world.entity.EquipmentSlot;

public interface EquipableItem {
	Set<EquipmentSlot> getCompatibleSlots();
}