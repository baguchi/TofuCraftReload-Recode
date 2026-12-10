package baguchi.tofucraft.item.dispenser;

import baguchi.tofucraft.item.tool.bucket.TofuMetalBucketItem;
import baguchi.tofucraft.registry.TofuDataComponents;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.DispensibleContainerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public class TofuMetalBucketDispenseBehavior implements DispenseBehavior {
	public static final TofuMetalBucketDispenseBehavior INSTANCE = new TofuMetalBucketDispenseBehavior();
	public static final MapCodec<TofuMetalBucketDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

	private TofuMetalBucketDispenseBehavior() {
	}

	@Override
	public DispenseBehavior.DispenseResult execute(BlockSource source, ItemStack dispensed) {
		LevelAccessor level = source.level();
		BlockPos pos = source.pos();
		Direction direction = source.state().getValue(DispenserBlock.FACING);
		BlockPos target = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
		BlockState blockState = level.getBlockState(target);
		if (blockState.getBlock() instanceof BucketPickup pickupSource) {
			// Neo: add blockstate context
			pickupSource.getPickupSound(blockState).ifPresent(soundEvent -> level.playSound(null, target, soundEvent, SoundSource.BLOCKS));
			level.gameEvent(null, GameEvent.FLUID_PICKUP, target);
			var containingHandler = new ItemStacksResourceHandler(2);
			containingHandler.set(0, ItemResource.of(dispensed), dispensed.getCount());
			var itemAccess = ItemAccess.forHandlerIndex(containingHandler, 0).oneByOne();

			var resourceHandler = itemAccess.getCapability(Capabilities.Fluid.ITEM);
			if (resourceHandler == null) {
				return DispenseResult.failure();
			}

			if (TofuMetalBucketItem.isBucketEmpty(dispensed)) {
				return this.fillBucket(source, dispensed, level, target, direction, blockState, containingHandler, resourceHandler);
			} else if (level instanceof Level level1) {
				return this.emptyBucket(source, dispensed, level1, target, containingHandler, resourceHandler);
			}
		}
		return DispenseResult.failure();
	}

	private DispenseBehavior.DispenseResult fillBucket(BlockSource source, ItemStack stack, LevelAccessor level, BlockPos pos, Direction facing, BlockState state, ItemStacksResourceHandler containingHandler, ResourceHandler<FluidResource> handler) {
		//pickup block
		if (!TofuMetalBucketItem.containsBlock(stack) && state.getBlock() instanceof BucketPickup bucketPickup && !(state.getBlock() instanceof LiquidBlock)) {
			var resultStack = bucketPickup.pickupBlock(null, level, pos, state);
			if (!resultStack.isEmpty()) {
				ItemStack usedStack = stack.copy();
				usedStack.setCount(1);
				usedStack.set(TofuDataComponents.STORED_BLOCK, state);
				if (stack.getCount() == 1) {
					return DispenseResult.success(usedStack);
				}
				return DispenseBehavior.consumeWithRemainder(source, stack, usedStack);
			}
		} else {
			try (var tx = Transaction.openRoot()) {
				if (!FluidUtil.tryPickupFluid(handler, null, source.level(), pos, facing.getOpposite(), tx).isEmpty()) {
					var stack0 = ItemUtil.getStack(containingHandler, 0);
					var stack1 = ItemUtil.getStack(containingHandler, 1);

					// Grow by 1 to match the shrink in consumeWithRemainder
					stack0.grow(1);
					return DispenseBehavior.consumeWithRemainder(source, stack0, stack1);
				}
			}
		}
		return DispenseBehavior.DispenseResult.failure();
	}


	private DispenseBehavior.DispenseResult emptyBucket(BlockSource source, ItemStack stack, Level level, BlockPos pos, ItemStacksResourceHandler containingHandler, ResourceHandler<FluidResource> handler) {
		if (TofuMetalBucketItem.containsBlock(stack)) {
			//place block
			BlockState block = stack.get(TofuDataComponents.STORED_BLOCK);
			if (block != null && block.getBlock().asItem() instanceof DispensibleContainerItem dispensibleContainerItem) {
				if (dispensibleContainerItem.emptyContents(null, level, pos, null, stack)) {
					dispensibleContainerItem.checkExtraContent(null, level, stack, pos);
					var workBucket = stack.copy();
					workBucket.remove(TofuDataComponents.STORED_BLOCK);
					return DispenseBehavior.consumeWithRemainder(source, stack, workBucket);
				} else {
					return DispenseResult.failure();
				}
			}
		} else if (TofuMetalBucketItem.getBucketedEntity(stack).isPresent()) {
			//place entity
			if (stack.getItem() instanceof TofuMetalBucketItem bucketItem) {
				if (TofuMetalBucketItem.hasFluid(stack)) {
					//fluid can only be placed correctly if the entity is not inside
					ItemStack workBucket = stack.copy();
					workBucket.remove(DataComponents.BUCKET_ENTITY_DATA);
					DispenseResult fluidResult = this.dispenseFluid(source, workBucket, level, pos, containingHandler, handler);
					bucketItem.spawnEntityFromBucket(null, level, stack, pos, true);
					return fluidResult;
				} else {
					return DispenseResult.success(bucketItem.spawnEntityFromBucket(null, level, stack, pos, true));
				}
			}
		}
		return this.dispenseFluid(source, stack, level, pos, containingHandler, handler);
	}

	private DispenseResult dispenseFluid(BlockSource source, ItemStack stack, Level level, BlockPos pos, ItemStacksResourceHandler containingHandler, ResourceHandler<FluidResource> handler) {
		try (var tx = Transaction.openRoot()) {
			if (!FluidUtil.tryPlaceFluid(handler, null, level, pos, false, tx).isEmpty()) {
				tx.commit();
				return DispenseResult.success(ItemUtil.getStack(containingHandler, 0));
			} else {
				return DispenseResult.failure();
			}
		}
	}


	@Override
	public MapCodec<TofuMetalBucketDispenseBehavior> codec() {
		return MAP_CODEC;
	}
}
