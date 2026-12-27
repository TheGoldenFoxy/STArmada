/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.starmada.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.starmada.StArmadaMod;

public class StArmadaModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, StArmadaMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SKIBIDI_ARMADA = REGISTRY.register("skibidi_armada",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.st_armada.skibidi_armada")).icon(() -> new ItemStack(StArmadaModItems.CAMERA_CORE.get())).displayItems((parameters, tabData) -> {
				tabData.accept(StArmadaModItems.CAMERA_CORE.get());
				tabData.accept(StArmadaModItems.SPEAKER_CORE.get());
				tabData.accept(StArmadaModItems.TV_CORE.get());
			}).build());
}