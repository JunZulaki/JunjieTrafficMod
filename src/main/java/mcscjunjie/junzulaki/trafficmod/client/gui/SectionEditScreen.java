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

import mcscjunjie.junzulaki.trafficmod.world.inventory.SectionEditMenu;
import mcscjunjie.junzulaki.trafficmod.TextEngine;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class SectionEditScreen extends AbstractContainerScreen<SectionEditMenu> {
	private final static HashMap<String, Object> guistate = SectionEditMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	EditBox section;
	Button button_edit;

	public SectionEditScreen(SectionEditMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 149;
		this.imageHeight = 84;
	}

	private BlockEntity getBlockEntity() {
		return world.getBlockEntity(new BlockPos(x, y, z));
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		section.render(guiGraphics, mouseX, mouseY, partialTicks);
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
		if (section.isFocused())
			return section.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public void containerTick() {
		super.containerTick();
		section.tick();
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.section_edit.label_section"), 11, 10, -1, false);
	}

	@Override
	public void init() {
		super.init();
		section = new EditBox(this.font, this.leftPos + 12, this.topPos + 29, 124, 18, Component.translatable("gui.junjietrafficmod.section_edit.section")) {
			@Override
			public void insertText(String text) {
				super.insertText(text);
				if (getValue().isEmpty())
					setSuggestion(Component.translatable("gui.junjietrafficmod.section_edit.section").getString());
				else
					setSuggestion(null);
			}

			@Override
			public void moveCursorTo(int pos) {
				super.moveCursorTo(pos);
				if (getValue().isEmpty())
					setSuggestion(Component.translatable("gui.junjietrafficmod.section_edit.section").getString());
				else
					setSuggestion(null);
			}
		};
		section.setSuggestion(Component.translatable("gui.junjietrafficmod.section_edit.section").getString());
		section.setMaxLength(32767);
		guistate.put("text:section", section);
		this.addWidget(this.section);
		// Prefill
		BlockEntity be = getBlockEntity();
		if (be != null) {
			CompoundTag data = be.getPersistentData();
			section.setValue(data.getString(TextEngine.SIGN_TEXT_NBT_KEY + 1));
		}
		button_edit = Button.builder(Component.translatable("gui.junjietrafficmod.section_edit.button_edit"), e -> {
			TextEngine.onEditButtonPressed(x, y, z, 1, section.getValue());
			if (world.isClientSide) {
				this.minecraft.player.closeContainer();
			}
		}).bounds(this.leftPos + 38, this.topPos + 55, 72, 20).build();
		guistate.put("button:button_edit", button_edit);
		this.addRenderableWidget(button_edit);
	}
}
