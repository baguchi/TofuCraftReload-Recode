package baguchi.tofucraft.client.registry;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.client.screen.SaltFurnaceScreen;
import baguchi.tofucraft.client.screen.TFOvenScreen;
import baguchi.tofucraft.client.screen.TFStorageScreen;
import baguchi.tofucraft.client.screen.TfCraftingTableScreen;
import baguchi.tofucraft.client.screen.TofuPotScreen;
import baguchi.tofucraft.inventory.SaltFurnaceMenu;
import baguchi.tofucraft.inventory.TFCraftingTableMenu;
import baguchi.tofucraft.inventory.TFOvenMenu;
import baguchi.tofucraft.inventory.TFStorageMenu;
import baguchi.tofucraft.inventory.TofuPotMenu;
import baguchi.tofucraft.registry.TofuMenus;
import net.minecraft.client.gui.screens.MenuScreens;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class TofuMenuScreens {
	public static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(TofuCraftReload.MODID);
	public static final DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<SaltFurnaceMenu, SaltFurnaceScreen>> SALT_FURNACE = MENU_SCREENS.registerScreen(TofuMenus.SALT_FURNACE, SaltFurnaceScreen::new);
	public static final DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<TFStorageMenu, TFStorageScreen>> TF_STORAGE = MENU_SCREENS.registerScreen(TofuMenus.TF_STORAGE, TFStorageScreen::new);
	public static final DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<TFOvenMenu, TFOvenScreen>> TF_OVEN = MENU_SCREENS.registerScreen(TofuMenus.TF_OVEN, TFOvenScreen::new);
	public static final DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<TFCraftingTableMenu, TfCraftingTableScreen>> TF_CRAFTING_TABLE = MENU_SCREENS.registerScreen(TofuMenus.TF_CRAFTING_TABLE, TfCraftingTableScreen::new);
	public static final DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<TofuPotMenu, TofuPotScreen>> TOFU_POT = MENU_SCREENS.registerScreen(TofuMenus.TOFU_POT, TofuPotScreen::new);
}
