package baguchi.tofucraft.item.dispenser;

import baguchi.tofucraft.datamap.TofuSignal;
import baguchi.tofucraft.registry.TofuDataMaps;
import baguchi.tofucraft.registry.TofuTags;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;

public class TofuScoopDispenseBehavior implements DispenseBehavior {
	public static final TofuScoopDispenseBehavior INSTANCE = new TofuScoopDispenseBehavior();
	public static final MapCodec<TofuScoopDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

	@Override
	public DispenseResult execute(BlockSource source, ItemStack dispensed) {
		BlockPos blockpos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
		BlockState state = source.level().getBlockState(blockpos);
		if (state.is(TofuTags.Blocks.PICKABLE_TOFU)) {
			ItemStack stack = new ItemStack(Item.BY_BLOCK.get(state.getBlock()));
			source.level().levelEvent(2001, blockpos, Block.getId(state));
			source.level().removeBlock(blockpos, false);
			TofuSignal harden = TofuDataMaps.TOFU_SIGNAL_DATA.get(state.getBlock());
			int i = harden != null ? harden.level() : 0;
			dispensed.hurtAndBreak(1 + i, source.level(), null, p_348118_ -> {
			});
			ItemEntity itemEntity = new ItemEntity(source.level(), blockpos.getX() + 0.5F, blockpos.getY() + 0.5F, blockpos.getZ() + 0.5F, stack);

			source.level().addFreshEntity(itemEntity);
			return DispenseResult.success(dispensed);
		}
		return DispenseResult.failure();
	}

	@Override
	public MapCodec<? extends DispenseBehavior> codec() {
		return MAP_CODEC;
	}
}
