package net.mcreator.boyboy.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class BoyboyiumIngotItem extends Item {
	public BoyboyiumIngotItem() {
		super(new Item.Properties().fireResistant().rarity(Rarity.RARE));
	}
}