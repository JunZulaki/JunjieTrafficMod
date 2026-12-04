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
import mcscjunjie.junzulaki.trafficmod.world.inventory.OverpassEditMenu;

import java.util.HashMap;

import com.mojang.blaze3d.systems.RenderSystem;

public class OverpassEditScreen extends AbstractContainerScreen<OverpassEditMenu> {
	private final static HashMap<String, Object> guistate = OverpassEditMenu.guistate;
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	EditBox direction;
	EditBox overpassname;
	EditBox line1;
	EditBox line2;
	Button button_edit;

	public OverpassEditScreen(OverpassEditMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 176;
		this.imageHeight = 212;
	}

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		direction.render(guiGraphics, mouseX, mouseY, partialTicks);
		overpassname.render(guiGraphics, mouseX, mouseY, partialTicks);
		line1.render(guiGraphics, mouseX, mouseY, partialTicks);
		line2.render(guiGraphics, mouseX, mouseY, partialTicks);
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
		if (overpassname.isFocused())
			return overpassname.keyPressed(key, b, c);
		if (line1.isFocused())
			return line1.keyPressed(key, b, c);
		if (line2.isFocused())
			return line2.keyPressed(key, b, c);
		return super.keyPressed(key, b, c);
	}

	@Override
	public void containerTick() {
		super.containerTick();
		direction.tick();
		overpassname.tick();
		line1.tick();
		line2.tick();
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.overpass_edit.label_overpass_sign"), 7, 8, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.overpass_edit.label_direction"), 7, 26, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.overpass_edit.label_overpass_name"), 7, 71, -1, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.junjietrafficmod.overpass_edit.label_info"), 7, 116, -1, false);
	}

	@Override
	public void init() {
		super.init();
		direction = new EditBox(this.font, this.leftPos + 8, this.topPos + 45, 25, 18, Component.translatable("gui.junjietrafficmod.overpass_edit.direction"));
		direction.setMaxLength(32767);
		guistate.put("text:direction", direction);
		this.addWidget(this.direction);
		overpassname = new EditBox(this.font, this.leftPos + 8, this.topPos + 90, 160, 18, Component.translatable("gui.junjietrafficmod.overpass_edit.overpassname"));
		overpassname.setMaxLength(32767);
		guistate.put("text:overpassname", overpassname);
		this.addWidget(this.overpassname);
		line1 = new EditBox(this.font, this.leftPos + 8, this.topPos + 135, 160, 18, Component.translatable("gui.junjietrafficmod.overpass_edit.line1"));
		line1.setMaxLength(32767);
		guistate.put("text:line1", line1);
		this.addWidget(this.line1);
		line2 = new EditBox(this.font, this.leftPos + 8, this.topPos + 162, 160, 18, Component.translatable("gui.junjietrafficmod.overpass_edit.line2"));
		line2.setMaxLength(32767);
		guistate.put("text:line2", line2);
		this.addWidget(this.line2);
		TextEngine.prefillEditBox(x, y, z, 1, direction);
		TextEngine.prefillEditBox(x, y, z, 2, overpassname);
		TextEngine.prefillEditBox(x, y, z, 3, line1);
		TextEngine.prefillEditBox(x, y, z, 4, line2);
		button_edit = Button.builder(Component.translatable("gui.junjietrafficmod.overpass_edit.button_edit"), e -> {
			TextEngine.onEditButtonPressed(x, y, z, 1, direction.getValue());
			TextEngine.onEditButtonPressed(x, y, z, 2, overpassname.getValue());
			TextEngine.onEditButtonPressed(x, y, z, 3, line1.getValue());
			TextEngine.onEditButtonPressed(x, y, z, 4, line2.getValue());
			this.minecraft.player.closeContainer();
		}).bounds(this.leftPos + 7, this.topPos + 186, 73, 20).build();
		guistate.put("button:button_edit", button_edit);
		this.addRenderableWidget(button_edit);
	}
}
