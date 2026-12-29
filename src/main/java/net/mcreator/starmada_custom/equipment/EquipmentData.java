package net.mcreator.starmada_custom.equipment;

import net.minecraft.world.item.ItemStack;

import java.util.EnumMap;
import java.util.Map;

public class EquipmentData {

	private final Map<EquipmentSlot, ItemStack> equipment = new EnumMap<>(EquipmentSlot.class);

	public EquipmentData() {
		for (EquipmentSlot slot : EquipmentSlot.values()) {
			equipment.put(slot,ItemStack.EMPTY);
		}
	}

	public ItemStack getEquipment(EquipmentSlot slot) {
		return equipment.get(slot).copy();
	}

	public void setEquipment(EquipmentSlot slot, ItemStack stack) {
		equipment.put(slot, stack.copy());
	}



}