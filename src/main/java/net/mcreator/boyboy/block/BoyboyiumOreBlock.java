package net.mcreator.boyboy.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;

import net.mcreator.boyboy.procedures.BoyboyiumOreAdditionalHarvestConditionProcedure;

public class BoyboyiumOreBlock extends Block {
	public BoyboyiumOreBlock() {
		super(BlockBehaviour.Properties.of().strength(9f, 7.2246740558f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}

	@Override
	public boolean canHarvestBlock(BlockState state, BlockGetter world, BlockPos pos, Player player) {
		return super.canHarvestBlock(state, world, pos, player) && BoyboyiumOreAdditionalHarvestConditionProcedure.execute(player);
	}
}