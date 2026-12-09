package baguchi.tofucraft.item;

import net.minecraft.world.item.PlaceOnFluidBlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

public class SeedAndRootItem extends PlaceOnFluidBlockItem {
	private final Block root;
	public SeedAndRootItem(Block p_220226_, Block root, Properties p_220227_) {
		super(p_220226_, p_220227_);
		this.root = root;
	}

	@Override
	protected boolean placeBlock(BlockPlaceContext context, BlockState state) {
		if (context.getLevel().getFluidState(context.getClickedPos().below()).is(Fluids.WATER) && context.getLevel().getBlockState(context.getClickedPos().below()).is(Blocks.WATER) && this.root.defaultBlockState().canSurvive(context.getLevel(), context.getClickedPos().below())) {
			context.getLevel().setBlock(context.getClickedPos().below(), this.root.defaultBlockState(), 11);
			return context.getLevel().setBlock(context.getClickedPos(), state, 27);
		} else {
			return false;
		}
	}

	@Override
	protected boolean mustSurvive() {
		return false;
	}
}
