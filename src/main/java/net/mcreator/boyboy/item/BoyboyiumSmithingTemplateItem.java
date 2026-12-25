package net.mcreator.boyboy.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class BoyboyiumSmithingTemplateItem extends Item {
	public BoyboyiumSmithingTemplateItem() {
		super(new Item.Properties().fireResistant().rarity(Rarity.RARE));
	}
}