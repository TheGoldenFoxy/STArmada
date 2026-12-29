package net.mcreator.starmada.potion;

import net.neoforged.neoforge.common.NeoForgeMod;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.starmada.StArmadaMod;

public class CallOfTheVoidMobEffect extends MobEffect {
	public CallOfTheVoidMobEffect() {
    	super(MobEffectCategory.HARMFUL, -16777216);
    	this.addAttributeModifier(Attributes.ATTACK_DAMAGE, ResourceLocation.fromNamespaceAndPath(StArmadaMod.MODID, "effect.call_of_the_void_0"), -1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    	this.addAttributeModifier(Attributes.ARMOR, ResourceLocation.fromNamespaceAndPath(StArmadaMod.MODID, "effect.call_of_the_void_1"), -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    	this.addAttributeModifier(Attributes.ARMOR_TOUGHNESS, ResourceLocation.fromNamespaceAndPath(StArmadaMod.MODID, "effect.call_of_the_void_2"), -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    	this.addAttributeModifier(Attributes.MAX_HEALTH, ResourceLocation.fromNamespaceAndPath(StArmadaMod.MODID, "effect.call_of_the_void_3"), -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    	this.addAttributeModifier(NeoForgeMod.NAMETAG_DISTANCE, ResourceLocation.fromNamespaceAndPath(StArmadaMod.MODID, "effect.call_of_the_void_4"), -1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
	}
}