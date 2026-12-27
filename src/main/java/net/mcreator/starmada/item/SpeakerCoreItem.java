package net.mcreator.starmada.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.mcreator.starmada_custom.items.cores.CoreItem;

public class SpeakerCoreItem extends CoreItem {
	public SpeakerCoreItem() {
		super(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC),
		1, // Gen Per Sec
        1000, // Max Energy
        0xFF0000 // Core Colour!!
		);
	}
}