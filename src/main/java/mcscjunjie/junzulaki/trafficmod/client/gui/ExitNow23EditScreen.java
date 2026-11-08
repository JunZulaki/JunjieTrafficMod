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
import mcscjunjie.junzulaki.trafficmod.world.inventory.ExitNow23EditMenu;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class ExitNow23EditScreen extends AbstractContainerScreen<ExitNow23EditMenu> {
	private final static HashMap<String, Object> guistate = ExitNow23EditMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	EditBox secondline;
	EditBox firstline;
	EditBox Pinyin;
	Button button_edit;

	public ExitNow23EditScreen(ExitNow23EditMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 245;
		this.imageHeight = 154;
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		secondline.render(guiGraphics, mouseX, mouseY, partialTicks);
		firstline.render(guiGraphics, mouseX, mouseY, partialTicks);
		Pinyin.render(guiGraphics, mouseX, mouseY, partialTicks);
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
		if (secondline.isFocused())
			return secondline.keyPressed(key, b, c);
		if (firstline.isFocused())
			return firstline.keyPressed(key, b, c);
		if (Pinyin.isFocused())
			return Pinyin.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public void containerTick() {
		super.containerTick();
		secondline.tick();
		firstline.tick();
		Pinyin.tick();
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.exit_now_23_edit.label_exit_sign"), 7, 6, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.exit_now_23_edit.label_first_line"), 7, 24, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.exit_now_23_edit.label_second_line"), 7, 78, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.exit_now_23_edit.label_pinyin"), 124, 78, -1, false);
	}

	@Override
	public void init() {
		super.init();
		secondline = new EditBox(this.font, this.leftPos + 8, this.topPos + 97, 106, 18, Component.translatable("gui.junjietrafficmod.exit_now_23_edit.secondline"));
		secondline.setMaxLength(32767);
		guistate.put("text:secondline", secondline);
		this.addWidget(this.secondline);
		firstline = new EditBox(this.font, this.leftPos + 8, this.topPos + 43, 223, 18, Component.translatable("gui.junjietrafficmod.exit_now_23_edit.firstline"));
		firstline.setMaxLength(32767);
		guistate.put("text:firstline", firstline);
		this.addWidget(this.firstline);
		Pinyin = new EditBox(this.font, this.leftPos + 125, this.topPos + 97, 106, 18, Component.translatable("gui.junjietrafficmod.exit_now_23_edit.Pinyin"));
		Pinyin.setMaxLength(32767);
		guistate.put("text:Pinyin", Pinyin);
		this.addWidget(this.Pinyin);
		TextEngine.prefillEditBox(x, y, z, 1, firstline);
		TextEngine.prefillEditBox(x, y, z, 2, secondline);
		TextEngine.prefillEditBox(x, y, z, 3, Pinyin);
		button_edit = Button.builder(Component.translatable("gui.junjietrafficmod.exit_now_23_edit.button_edit"), e -> {
			TextEngine.onEditButtonPressed(x, y, z, 1, firstline.getValue());
			TextEngine.onEditButtonPressed(x, y, z, 2, secondline.getValue());
			TextEngine.onEditButtonPressed(x, y, z, 3, Pinyin.getValue());
			this.minecraft.player.closeContainer();
		}).bounds(this.leftPos + 7, this.topPos + 123, 73, 20).build();
		guistate.put("button:button_edit", button_edit);
		this.addRenderableWidget(button_edit);
	}
}
