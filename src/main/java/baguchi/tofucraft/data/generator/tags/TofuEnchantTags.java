package baguchi.tofucraft.data.generator.tags;

import baguchi.tofucraft.registry.TofuEnchantments;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EnchantmentTagsProvider;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.concurrent.CompletableFuture;

public class TofuEnchantTags extends EnchantmentTagsProvider {
	public TofuEnchantTags(PackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
		super(output, completableFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider p_256380_) {
		HolderLookup<Enchantment> lookup = p_256380_.lookupOrThrow(Registries.ENCHANTMENT);
		this.tag(EnchantmentTags.TOOLTIP_ORDER).add(
				TofuEnchantments.BATCH,
				TofuEnchantments.DRAIN,
				TofuEnchantments.EFFECT_PROTECTION,
				TofuEnchantments.SHAPED_BEAN
		);
		this.tag(EnchantmentTags.NON_TREASURE).add(
				TofuEnchantments.SHAPED_BEAN
		);

		this.tag(EnchantmentTags.TREASURE)
				.add(
						TofuEnchantments.BATCH,
						TofuEnchantments.DRAIN,
						TofuEnchantments.EFFECT_PROTECTION
				);
	}
}
