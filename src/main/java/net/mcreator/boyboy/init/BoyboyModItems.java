/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.boyboy.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.boyboy.item.*;
import net.mcreator.boyboy.BoyboyMod;

public class BoyboyModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(BoyboyMod.MODID);
	public static final DeferredItem<Item> BOYBOYIUM_INGOT;
	public static final DeferredItem<Item> BOYBOYIUM_ORE;
	public static final DeferredItem<Item> BOYBOYIUM_BLOCK;
	public static final DeferredItem<Item> BOYBOYIUM_PICKAXE;
	public static final DeferredItem<Item> BOYBOYIUM_AXE;
	public static final DeferredItem<Item> BOYBOYIUM_SWORD;
	public static final DeferredItem<Item> BOYBOYIUM_SHOVEL;
	public static final DeferredItem<Item> BOYBOYIUM_HOE;
	public static final DeferredItem<Item> BOYBOYIUM_ARMOR_HELMET;
	public static final DeferredItem<Item> BOYBOYIUM_ARMOR_CHESTPLATE;
	public static final DeferredItem<Item> BOYBOYIUM_ARMOR_LEGGINGS;
	public static final DeferredItem<Item> BOYBOYIUM_ARMOR_BOOTS;
	public static final DeferredItem<Item> BOYBOYIUM_SMITHING_TEMPLATE;
	public static final DeferredItem<Item> RAW_BOYBOYIUM;
	static {
		BOYBOYIUM_INGOT = REGISTRY.register("boyboyium_ingot", BoyboyiumIngotItem::new);
		BOYBOYIUM_ORE = block(BoyboyModBlocks.BOYBOYIUM_ORE, new Item.Properties().rarity(Rarity.RARE).fireResistant());
		BOYBOYIUM_BLOCK = block(BoyboyModBlocks.BOYBOYIUM_BLOCK, new Item.Properties().rarity(Rarity.RARE));
		BOYBOYIUM_PICKAXE = REGISTRY.register("boyboyium_pickaxe", BoyboyiumPickaxeItem::new);
		BOYBOYIUM_AXE = REGISTRY.register("boyboyium_axe", BoyboyiumAxeItem::new);
		BOYBOYIUM_SWORD = REGISTRY.register("boyboyium_sword", BoyboyiumSwordItem::new);
		BOYBOYIUM_SHOVEL = REGISTRY.register("boyboyium_shovel", BoyboyiumShovelItem::new);
		BOYBOYIUM_HOE = REGISTRY.register("boyboyium_hoe", BoyboyiumHoeItem::new);
		BOYBOYIUM_ARMOR_HELMET = REGISTRY.register("boyboyium_armor_helmet", BoyboyiumArmorItem.Helmet::new);
		BOYBOYIUM_ARMOR_CHESTPLATE = REGISTRY.register("boyboyium_armor_chestplate", BoyboyiumArmorItem.Chestplate::new);
		BOYBOYIUM_ARMOR_LEGGINGS = REGISTRY.register("boyboyium_armor_leggings", BoyboyiumArmorItem.Leggings::new);
		BOYBOYIUM_ARMOR_BOOTS = REGISTRY.register("boyboyium_armor_boots", BoyboyiumArmorItem.Boots::new);
		BOYBOYIUM_SMITHING_TEMPLATE = REGISTRY.register("boyboyium_smithing_template", BoyboyiumSmithingTemplateItem::new);
		RAW_BOYBOYIUM = REGISTRY.register("raw_boyboyium", RawBoyboyiumItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}