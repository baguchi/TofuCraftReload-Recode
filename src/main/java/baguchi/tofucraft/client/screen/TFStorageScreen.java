package baguchi.tofucraft.client.screen;

import baguchi.tofucraft.TofuCraftReload;
import baguchi.tofucraft.blockentity.fluid.FluidContainer;
import baguchi.tofucraft.blockentity.tfenergy.TFStorageBlockEntity;
import baguchi.tofucraft.client.ClientProxy;
import baguchi.tofucraft.inventory.TFStorageMenu;
import baguchi.tofucraft.registry.TofuFluids;
import baguchi.tofucraft.utils.ClientUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;


public class TFStorageScreen extends AbstractContainerScreen<TFStorageMenu> {
	private static final Identifier texture = Identifier.fromNamespaceAndPath(TofuCraftReload.MODID, "textures/gui/tf_storage.png");
	private static final Component MISSING_ITEM_TOOLTIP = Component.translatable("container.tofucraft.tf_storage.missing_item_tooltip_consume");
	private static final Component MISSING_ITEM_TOOLTIP_2 = Component.translatable("container.tofucraft.tf_storage.missing_item_tooltip_repair");
	public TFStorageScreen(TFStorageMenu p_i51104_1_, Inventory p_i51104_3_, Component p_i51104_4_) {
		super(p_i51104_1_, p_i51104_3_, p_i51104_4_);
	}

	public void init() {
		super.init();
		this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics) {
		super.extractRenderState(graphics);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor graphics) {
		super.extractBackground(graphics);

		int i = this.leftPos;
		int j = this.topPos;
		graphics.blit(GuiPipeline.TEXTURED, texture, i, j, 0, 0, this.imageWidth, this.imageHeight, 256, 256);

		if (ClientProxy.PROXY.getRefrencedTE() instanceof TFStorageBlockEntity && !((TFStorageBlockEntity) ClientProxy.PROXY.getRefrencedTE()).getTank().getResource(0).isEmpty()) {
			FluidContainer fluidTank = ((TFStorageBlockEntity) ClientProxy.PROXY.getRefrencedTE()).getTank();
			int heightInd = (int) (44.0F * fluidTank.getAmountAsInt(0) / fluidTank.getCapacityAsInt(0, FluidResource.of(TofuFluids.SOYMILK)));
			if (heightInd > 0)
				ClientUtils.renderFluidStack(graphics, i + 145, j + 69, 10, heightInd, fluidTank.getResource(0).getFluid());
		}
		graphics.pose().pushMatrix();
		FluidStack fluidTank2 = new FluidStack(TofuFluids.SOYMILK.get(), 1000);
		int heightInd2 = (int) (44.0F * menu.getTFEnergy() / menu.getTFMaxEnergy());
		if (heightInd2 > 0)
			ClientUtils.renderFluidStack(graphics, i + 76, j + 69, 10, heightInd2, fluidTank2.getFluid());
		graphics.pose().popMatrix();
	}


	@Override
	protected void updateSlotWidgets() {
		List<SlotWidget> widgets = new ArrayList<>();

		for (Slot slot : this.menu.slots) {
			widgets.add(
					new SlotWidget(
							slot,
							this.minecraft,
							this.imageWidth,
							this.leftPos,
							this.topPos,
							SlotWidget.defaultTooltipWithCustomEmpty(this.minecraft, this::createEmptySlotTooltip)
					)
			);
		}

		this.setSlotWidgets(widgets);
	}

	private @Nullable Tooltip createEmptySlotTooltip(Slot slot) {
		if (slot.index == 0) {
			return slot.getItem().isEmpty() ? Tooltip.create(MISSING_ITEM_TOOLTIP) : null;
		} else if (slot.index == 1) {
			return slot.getItem().isEmpty() ? Tooltip.create(MISSING_ITEM_TOOLTIP_2) : null;

		}
		return null;
	}

}