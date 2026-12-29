package net.mcreator.starmada_custom.equipment;

import java.util.List;
import net.mcreator.starmada_custom.equipment.EquipmentSlot;

public enum EquipmentPart {
    HEAD(
		EquipmentSlot.HEAD,
		EquipmentSlot.LEFT_HEAD,
		EquipmentSlot.RIGHT_HEAD
    	),
    CHEST(
		EquipmentSlot.CORE,
		EquipmentSlot.CORE_ADDON_1,
		EquipmentSlot.CORE_ADDON_2,
		EquipmentSlot.BELT
    	),
    BACK(
		EquipmentSlot.BACK,
		EquipmentSlot.LEFT_BACK,
		EquipmentSlot.RIGHT_BACK
    	),
    ARMS(
    	//LEFT
		EquipmentSlot.LEFT_LOWER_ARM,
		EquipmentSlot.LEFT_UPPER_ARM,
		EquipmentSlot.LEFT_SHOULDER,
		EquipmentSlot.LEFT_BACK_SHOULDER,
		//RIGHT
		EquipmentSlot.RIGHT_LOWER_ARM,
		EquipmentSlot.RIGHT_UPPER_ARM,
		EquipmentSlot.RIGHT_SHOULDER,
		EquipmentSlot.RIGHT_BACK_SHOULDER
    	),
    ESSENCE(
		EquipmentSlot.ESSENCE
    	);

    	private final List<EquipmentSlot> slots;

    	EquipmentPart(EquipmentSlot... slots) {
    		this.slots = List.of(slots);
    	}

    	public List<EquipmentSlot> getSlots() {
    		return slots;
    	}
}