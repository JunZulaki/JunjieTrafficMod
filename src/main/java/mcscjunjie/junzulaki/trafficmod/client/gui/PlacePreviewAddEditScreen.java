package mcscjunjie.junzulaki.trafficmod.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.BlockPos;

import mcscjunjie.junzulaki.trafficmod.world.inventory.PlacePreviewAddEditMenu;
import mcscjunjie.junzulaki.trafficmod.TextEngine;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class PlacePreviewAddEditScreen extends AbstractContainerScreen<PlacePreviewAddEditMenu> {
	private final static HashMap<String, Object> guistate = PlacePreviewAddEditMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	EditBox destination;
	EditBox province;
	EditBox distance;
	Button button_edit;

	public PlacePreviewAddEditScreen(PlacePreviewAddEditMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 91;
		this.imageHeight = 174;
	}

	private BlockEntity getBlockEntity() {
		return world.getBlockEntity(new BlockPos(x, y, z));
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		destination.render(guiGraphics, mouseX, mouseY, partialTicks);
		province.render(guiGraphics, mouseX, mouseY, partialTicks);
		distance.render(guiGraphics, mouseX, mouseY, partialTicks);
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		if (destination.isFocused())
			return destination.keyPressed(key, b, c);
		if (province.isFocused())
			return province.keyPressed(key, b, c);
		if (distance.isFocused())
			return distance.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public void containerTick() {
		super.containerTick();
		destination.tick();
		province.tick();
		distance.tick();
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.place_preview_add_edit.label_destination"), 9, 10, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.place_preview_add_edit.label_distance"), 9, 100, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.place_preview_add_edit.label_province"), 9, 55, -1, false);
	}

	@Override
	public void init() {
		super.init();
		destination = new EditBox(this.font, this.leftPos + 10, this.topPos + 29, 70, 18, Component.translatable("gui.junjietrafficmod.place_preview_add_edit.destination"));
		destination.setMaxLength(32767);
		guistate.put("text:destination", destination);
		this.addWidget(this.destination);
		province = new EditBox(this.font, this.leftPos + 10, this.topPos + 74, 70, 18, Component.translatable("gui.junjietrafficmod.place_preview_add_edit.province"));
		province.setMaxLength(32767);
		guistate.put("text:province", province);
		this.addWidget(this.province);
		distance = new EditBox(this.font, this.leftPos + 10, this.topPos + 119, 70, 18, Component.translatable("gui.junjietrafficmod.place_preview_add_edit.distance"));
		distance.setMaxLength(32767);
		guistate.put("text:distance", distance);
		this.addWidget(this.distance);
		// Prefill
		BlockEntity be = getBlockEntity();
		if (be != null) {
			CompoundTag data = be.getPersistentData();
			destination.setValue(data.getString(TextEngine.SIGN_TEXT_NBT_KEY + 1));
			province.setValue(data.getString(TextEngine.SIGN_TEXT_NBT_KEY + 2));
			distance.setValue(data.getString(TextEngine.SIGN_TEXT_NBT_KEY + 3));
		}
		button_edit = Button.builder(Component.translatable("gui.junjietrafficmod.place_preview_add_edit.button_edit"), e -> {
			TextEngine.onEditButtonPressed(x, y, z, 1, destination.getValue());
			TextEngine.onEditButtonPressed(x, y, z, 2, province.getValue());
			TextEngine.onEditButtonPressed(x, y, z, 3, distance.getValue());
			if (world.isClientSide) {
				this.minecraft.player.closeContainer();
			}
		}).bounds(this.leftPos + 9, this.topPos + 145, 72, 20).build();
		guistate.put("button:button_edit", button_edit);
		this.addRenderableWidget(button_edit);
	}
}
