package com.multiarmor.client.gui;

import com.multiarmor.MultiArmor;
import com.multiarmor.menu.MovableSlot;
import com.multiarmor.menu.MultiArmorMenu;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class MultiArmorScreen extends AbstractContainerScreen<MultiArmorMenu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(MultiArmor.MODID, "textures/gui/multi_armor_gui.png");
    private int scrollRow = 0;

    public MultiArmorScreen(MultiArmorMenu menu, Inventory inv, Component title) { super(menu, inv, title); this.imageWidth = 194; this.imageHeight = 198; }

    @Override protected void init() { super.init(); updateSlotPositions(); }

    private void updateSlotPositions() {

        int activos = this.menu.getConjuntosActivos();

        for (int set = 0; set < 10; set++) {

            boolean visible =
                    (set < activos)
                            && (set >= scrollRow && set < scrollRow + 4);

            int yPos =
                    visible
                            ? (22 + ((set - scrollRow) * 38))
                            : -2000;

            for (int p = 0; p < 4; p++) {

                ((MovableSlot) this.menu.slots.get(
                        5 + (set * 4) + p
                )).moveTo(
                        98 + (p * 18),
                        yPos
                );
            }
        }
    }

    @Override public boolean mouseScrolled(double mX, double mY, double sX, double sY) {
        scrollRow = Math.max(0, Math.min(Math.max(0, this.menu.getConjuntosActivos() - 2), (int)(scrollRow - sY)));
        updateSlotPositions(); return true;
    }

    @Override protected void renderBg(GuiGraphics gui, float pt, int mX, int mY) {
        gui.blit(TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight);
        InventoryScreen.renderEntityInInventoryFollowsMouse(gui, leftPos + 26, topPos + 8, leftPos + 75, topPos + 78, 30, 0.0625F, mX, mY, this.minecraft.player);
        for (int set = 0; set < this.menu.getConjuntosActivos(); set++) {
            if (set >= scrollRow && set < scrollRow + 2) {
                for (int p = 0; p < 4; p++) gui.blit(TEXTURE, leftPos + 97 + (p * 18), topPos + 21 + ((set - scrollRow) * 38), 0, 198, 18, 18);
            }
        }
    }

    @Override protected void renderLabels(GuiGraphics gui, int mX, int mY) {
        super.renderLabels(gui, mX, mY);
        for (int i = 0; i < 2; i++) {
            int set = scrollRow + i;
            if (set < this.menu.getConjuntosActivos()) gui.drawString(this.font, "Set " + (set + 1), 98, 11 + (i * 38), 4210752, false);
        }
    }

    @Override public void render(GuiGraphics gui, int mX, int mY, float pt) {
        this.renderBackground(gui, mX, mY, pt);
        super.render(gui, mX, mY, pt);
        this.renderTooltip(gui, mX, mY);
    }
}