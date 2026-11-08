package mcscjunjie.junzulaki.trafficmod.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import mcscjunjie.junzulaki.trafficmod.TextEngine;
import mcscjunjie.junzulaki.trafficmod.world.inventory.DirectionEditMenu;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class DirectionEditScreen extends AbstractContainerScreen<DirectionEditMenu> {
	private final static HashMap<String, Object> guistate = DirectionEditMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	EditBox direction;
	Button button_edit;

	public DirectionEditScreen(DirectionEditMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 176;
		this.imageHeight = 99;
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		direction.render(guiGraphics, mouseX, mouseY, partialTicks);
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
		if (direction.isFocused())
			return direction.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public void containerTick() {
		super.containerTick();
		direction.tick();
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.direction_edit.label_sign_text_edit"), 9, 8, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.direction_edit.label_direction"), 9, 26, -1, false);
	}

	@Override
	public void init() {
		super.init();
		direction = new EditBox(this.font, this.leftPos + 10, this.topPos + 44, 155, 18, Component.translatable("gui.junjietrafficmod.direction_edit.direction"));
		direction.setMaxLength(32767);
		guistate.put("text:direction", direction);
		this.addWidget(this.direction);
		TextEngine.prefillEditBox(x, y, z, 1, direction);
		button_edit = Button.builder(Component.translatable("gui.junjietrafficmod.direction_edit.button_edit"), e -> {
			TextEngine.onEditButtonPressed(x, y, z, 1, direction.getValue());
			this.minecraft.player.closeContainer();
		}).bounds(this.leftPos + 9, this.topPos + 70, 73, 20).build();
		guistate.put("button:button_edit", button_edit);
		this.addRenderableWidget(button_edit);
	}
}
