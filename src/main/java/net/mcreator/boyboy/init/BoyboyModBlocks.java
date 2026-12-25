/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.boyboy.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.mcreator.boyboy.block.BoyboyiumOreBlock;
import net.mcreator.boyboy.block.BoyboyiumBlockBlock;
import net.mcreator.boyboy.BoyboyMod;

public class BoyboyModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(BoyboyMod.MODID);
	public static final DeferredBlock<Block> BOYBOYIUM_ORE;
	public static final DeferredBlock<Block> BOYBOYIUM_BLOCK;
	static {
		BOYBOYIUM_ORE = REGISTRY.register("boyboyium_ore", BoyboyiumOreBlock::new);
		BOYBOYIUM_BLOCK = REGISTRY.register("boyboyium_block", BoyboyiumBlockBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}