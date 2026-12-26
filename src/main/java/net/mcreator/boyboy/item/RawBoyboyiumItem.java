package net.mcreator.boyboy.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class RawBoyboyiumItem extends Item {
	public RawBoyboyiumItem() {
		super(new Item.Properties().fireResistant().rarity(Rarity.RARE));
	}
}