package net.mcreator.starmada.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;

import net.mcreator.starmada.procedures.MIKUMIKURightclickedProcedure;

public class MIKUMIKUItem extends Item {
	public MIKUMIKUItem() {
		super(new Item.Properties().stacksTo(1));
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
		InteractionResultHolder<ItemStack> ar = super.use(world, entity, hand);
		MIKUMIKURightclickedProcedure.execute(entity);
		return ar;
	}
}