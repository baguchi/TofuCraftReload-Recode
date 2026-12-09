package baguchi.tofucraft.fluid;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.FluidState;

public class ModFlowingFluid extends FlowingFluid {
	public ModFlowingFluid(Properties properties) {
		super(properties);
	}

	@Override
	protected boolean canBeReplacedWith(FluidState fluidState, BlockGetter blockGetter, BlockPos blockPos, FluidState fluidState1, Direction direction) {
		return false;
	}

	@Override
	public int getTickDelay(LevelReader levelReader) {
		return 0;
	}

	@Override
	protected BlockState createLegacyBlock(FluidState fluidState) {
		return Blocks.AIR.defaultBlockState();
	}

	@Override
	protected boolean canConvertToSource(ServerLevel serverLevel) {
		return false;
	}

	@Override
	protected int getSlopeFindDistance(LevelReader levelReader) {
		return 0;
	}

	@Override
	protected int getDropOff(LevelReader levelReader) {
		return 0;
	}
}
