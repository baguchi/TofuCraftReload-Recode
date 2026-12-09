package baguchi.tofucraft.registry;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.inventory.SaltFurnaceMenu;
import baguchi.tofucraft.inventory.TFCraftingTableMenu;
import baguchi.tofucraft.inventory.TFOvenMenu;
import baguchi.tofucraft.inventory.TFStorageMenu;
import baguchi.tofucraft.inventory.TofuPotMenu;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TofuMenus {
	public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(BuiltInRegistries.MENU, TofuCraftReload.MODID);


	public static final DeferredHolder<MenuType<?>, MenuType<SaltFurnaceMenu>> SALT_FURNACE = MENU_TYPES.register("salt_furnace", () -> new MenuType<>(SaltFurnaceMenu::new, FeatureFlags.DEFAULT_FLAGS));

	public static final DeferredHolder<MenuType<?>, MenuType<TFStorageMenu>> TF_STORAGE = MENU_TYPES.register("tf_storage", () -> new MenuType<>(TFStorageMenu::new, FeatureFlags.DEFAULT_FLAGS));
	public static final DeferredHolder<MenuType<?>, MenuType<TFOvenMenu>> TF_OVEN = MENU_TYPES.register("tf_oven", () -> new MenuType<>(TFOvenMenu::new, FeatureFlags.DEFAULT_FLAGS));
	public static final DeferredHolder<MenuType<?>, MenuType<TofuPotMenu>> TOFU_POT = MENU_TYPES.register("tofu_pot", () -> IMenuTypeExtension.create(TofuPotMenu::new));
	public static final DeferredHolder<MenuType<?>, MenuType<TFCraftingTableMenu>> TF_CRAFTING_TABLE = MENU_TYPES.register("tf_crafting_table", () -> IMenuTypeExtension.create(TFCraftingTableMenu::new));

}
