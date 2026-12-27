/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.starmada.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import net.mcreator.starmada.item.CameraCoreItem;
import net.mcreator.starmada.StArmadaMod;

public class StArmadaModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(StArmadaMod.MODID);
	public static final DeferredItem<Item> CAMERA_CORE;
	static {
		CAMERA_CORE = REGISTRY.register("camera_core", CameraCoreItem::new);
	}
	// Start of user code block custom items
	// End of user code block custom items
}