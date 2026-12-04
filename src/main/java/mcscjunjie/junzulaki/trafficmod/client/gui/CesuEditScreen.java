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
import mcscjunjie.junzulaki.trafficmod.world.inventory.CesuEditMenu;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class CesuEditScreen extends AbstractContainerScreen<CesuEditMenu> {
	private final static HashMap<String, Object> guistate = CesuEditMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	EditBox length;
	Button button_edit;

	public CesuEditScreen(CesuEditMenu container, Inventory inventory, Component text) {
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
		length.render(guiGraphics, mouseX, mouseY, partialTicks);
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
		if (length.isFocused())
			return length.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public void containerTick() {
		super.containerTick();
		length.tick();
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.cesu_edit.label_road_sign_edit"), 9, 8, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.cesu_edit.label_length"), 9, 26, -1, false);
	}

	@Override
	public void init() {
		super.init();
		length = new EditBox(this.font, this.leftPos + 10, this.topPos + 45, 155, 18, Component.translatable("gui.junjietrafficmod.cesu_edit.length"));
		length.setMaxLength(32767);
		guistate.put("text:length", length);
		this.addWidget(this.length);
		TextEngine.prefillEditBox(x, y, z, 1, length);
		button_edit = Button.builder(Component.translatable("gui.junjietrafficmod.cesu_edit.button_edit"), e -> {
			TextEngine.onEditButtonPressed(x, y, z, 1, length.getValue());
			this.minecraft.player.closeContainer();
		}).bounds(this.leftPos + 9, this.topPos + 71, 73, 20).build();
		guistate.put("button:button_edit", button_edit);
		this.addRenderableWidget(button_edit);
	}
}
