package net.chaolux.lendersdelight.client.gui;

import net.chaolux.lendersdelight.coomon.block.entity.PulsatingCraftingTableBlockEntity;
import net.chaolux.lendersdelight.coomon.block.entity.container.PulsatingCraftingTableMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class PulsatingCraftingTableScreen extends AbstractContainerScreen<PulsatingCraftingTableMenu> {
    private static final ResourceLocation PULSATING_CRAFTING_TABLE=new ResourceLocation("lendersdelight","textures/gui/container/pulsating_crafting_table.png");
    public PulsatingCraftingTableScreen(PulsatingCraftingTableMenu pulsatingCraftingTableMenu, Inventory inventory, Component component) {
        super(pulsatingCraftingTableMenu,inventory,component);
    }

    @Override
    public void render(GuiGraphics guiGraphics,int x,int y,float value) {
        renderBackground(guiGraphics);
        super.render(guiGraphics,x,y,value);
        renderTooltip(guiGraphics,x,y);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics,float value,int x,int y) {
        guiGraphics.blit(PULSATING_CRAFTING_TABLE,leftPos,topPos,0,0,imageWidth,imageHeight);
    }
}
