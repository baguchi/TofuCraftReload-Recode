package baguchan.tofucraft.item;

import baguchan.tofucraft.registry.TofuItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class KoujiBaseItem extends Item {
	public KoujiBaseItem(Properties tab) {
		super(tab);
	}

	@Override
	public void inventoryTick(ItemStack stack, Level level, Entity entity, int p_41407_, boolean p_41408_) {
		super.inventoryTick(stack, level, entity, p_41407_, p_41408_);

		long minutes = (level.getGameTime() / 1200);

		CompoundTag compoundtag = stack.getOrCreateTag();
		if (entity instanceof Player) {
			Player player = (Player) entity;
			if (compoundtag.contains("FermentationMinutes")) {
				long storedMinutes = compoundtag.getLong("FermentationMinutes");
				if (minutes >= storedMinutes + 5) {
					ItemStack newstack = new ItemStack(TofuItems.KOUJI.get(), 1);
					player.getInventory().add(newstack);
					stack.shrink(1);
				}
			}
			//Prevent immediate syncing when items are added to the inventory.
			if (stack.getPopTime() <= 0) {
				if (level.getGameTime() % 20 == 0 && (!compoundtag.contains("FermentationMinutes") || compoundtag.getInt("FermentationMinutes") - 1 > minutes)) {
					compoundtag.putLong("FermentationMinutes", minutes);
				}
			}

		}
	}

	@Override
	public void onCraftedBy(ItemStack stack, Level level, Player player) {
		super.onCraftedBy(stack, level, player);
		CompoundTag compoundtag = stack.getOrCreateTag();
		long minutes = (level.getGameTime() / 1200);

		compoundtag.putLong("FermentationMinutes", minutes);
	}
}
