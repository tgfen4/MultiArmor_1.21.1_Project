package com.multiarmor.menu;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

public class MovableSlot extends SlotItemHandler {

    public MovableSlot(IItemHandler itemHandler, int index, int xPosition, int yPosition) {
        super(itemHandler, index, xPosition, yPosition);
    }

    public void moveTo(int newX, int newY) {
        try {
            var fieldX = net.minecraft.world.inventory.Slot.class.getDeclaredField("x");
            var fieldY = net.minecraft.world.inventory.Slot.class.getDeclaredField("y");
            fieldX.setAccessible(true);
            fieldY.setAccessible(true);
            fieldX.set(this, newX);
            fieldY.set(this, newY);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}