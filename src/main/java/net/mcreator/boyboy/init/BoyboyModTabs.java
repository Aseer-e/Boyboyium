/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.boyboy.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.boyboy.BoyboyMod;

public class BoyboyModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BoyboyMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BOYBOY = REGISTRY.register("boyboy",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.boyboy.boyboy")).icon(() -> new ItemStack(BoyboyModBlocks.BOYBOYIUM_ORE.get())).displayItems((parameters, tabData) -> {
				tabData.accept(BoyboyModItems.BOYBOYIUM_INGOT.get());
				tabData.accept(BoyboyModBlocks.BOYBOYIUM_ORE.get().asItem());
				tabData.accept(BoyboyModBlocks.BOYBOYIUM_BLOCK.get().asItem());
				tabData.accept(BoyboyModItems.BOYBOYIUM_PICKAXE.get());
				tabData.accept(BoyboyModItems.BOYBOYIUM_AXE.get());
				tabData.accept(BoyboyModItems.BOYBOYIUM_SWORD.get());
				tabData.accept(BoyboyModItems.BOYBOYIUM_SHOVEL.get());
				tabData.accept(BoyboyModItems.BOYBOYIUM_HOE.get());
				tabData.accept(BoyboyModItems.BOYBOYIUM_ARMOR_HELMET.get());
				tabData.accept(BoyboyModItems.BOYBOYIUM_ARMOR_CHESTPLATE.get());
				tabData.accept(BoyboyModItems.BOYBOYIUM_ARMOR_LEGGINGS.get());
				tabData.accept(BoyboyModItems.BOYBOYIUM_ARMOR_BOOTS.get());
				tabData.accept(BoyboyModItems.BOYBOYIUM_SMITHING_TEMPLATE.get());
				tabData.accept(BoyboyModItems.RAW_BOYBOYIUM.get());
			}).build());
}