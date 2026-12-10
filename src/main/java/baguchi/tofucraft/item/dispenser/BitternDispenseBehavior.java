package baguchi.tofucraft.item.dispenser;

import baguchi.tofucraft.utils.RecipeHelper;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.material.FluidState;

public class BitternDispenseBehavior implements DispenseBehavior {
	public static final BitternDispenseBehavior INSTANCE = new BitternDispenseBehavior();
	public static final MapCodec<BitternDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

	@Override
	public DispenseResult execute(BlockSource source, ItemStack dispensed) {
		BlockPos blockpos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
		FluidState fluidState = source.level().getFluidState(blockpos);

		ItemStack result = RecipeHelper.getBitternResult(source.level(), fluidState.getType(), dispensed.copyWithCount(1));
		if (result != null) {
			source.level().setBlock(blockpos, Block.byItem(result.getItem()).defaultBlockState(), 11);
			source.level().levelEvent(2001, blockpos, Block.getId(source.level().getBlockState(blockpos)));
			return DispenseBehavior.consumeWithRemainder(source, dispensed, new ItemStack(Items.GLASS_BOTTLE));
		}
		return DispenseResult.failure();
	}

	@Override
	public MapCodec<? extends DispenseBehavior> codec() {
		return MAP_CODEC;
	}
}
