/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.starmada.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import net.mcreator.starmada.item.TVCoreItem;
import net.mcreator.starmada.item.SpeakerCoreItem;
import net.mcreator.starmada.item.MIKUMIKUItem;
import net.mcreator.starmada.item.CameraCoreItem;
import net.mcreator.starmada.StArmadaMod;

public class StArmadaModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(StArmadaMod.MODID);
	public static final DeferredItem<Item> CAMERA_CORE;
	public static final DeferredItem<Item> SPEAKER_CORE;
	public static final DeferredItem<Item> TV_CORE;
	public static final DeferredItem<Item> MIKUMIKU;
	static {
		CAMERA_CORE = REGISTRY.register("camera_core", CameraCoreItem::new);
		SPEAKER_CORE = REGISTRY.register("speaker_core", SpeakerCoreItem::new);
		TV_CORE = REGISTRY.register("tv_core", TVCoreItem::new);
		MIKUMIKU = REGISTRY.register("mikumiku", MIKUMIKUItem::new);
	}
	// Start of user code block custom items
	// End of user code block custom items
}