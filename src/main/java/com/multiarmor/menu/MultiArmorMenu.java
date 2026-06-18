package com.multiarmor.menu;

import com.multiarmor.registry.ModAttachments;
import com.multiarmor.registry.ModMenus;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;

import net.neoforged.neoforge.items.IItemHandler;

public class MultiArmorMenu extends AbstractContainerMenu {

    private final Player player;

    public MultiArmorMenu(int containerId, Inventory playerInventory) {

        super(ModMenus.MULTI_ARMOR_MENU.get(), containerId);

        this.player = playerInventory.player;

        IItemHandler customArmorHandler =
                this.player.getData(ModAttachments.CUSTOM_ARMOR);

        // Slots Vanilla
        final EquipmentSlot[] slotTypes = {
                EquipmentSlot.HEAD,
                EquipmentSlot.CHEST,
                EquipmentSlot.LEGS,
                EquipmentSlot.FEET
        };

        for (int i = 0; i < 4; ++i) {

            final EquipmentSlot equipmentSlot = slotTypes[i];

            this.addSlot(new Slot(
                    playerInventory,
                    39 - i,
                    -18,
                    8 + i * 18
            ) {

                @Override
                public boolean mayPlace(ItemStack stack) {

                    return stack.getItem() instanceof ArmorItem armor
                            && armor.getType().getSlot() == equipmentSlot;
                }
            });
        }

        this.addSlot(new Slot(
                playerInventory,
                40,
                -18,
                80
        ));

        // 20 slots custom
        for (int set = 0; set < 10; set++) {

            final int currentSet = set;

            for (int piece = 0; piece < 4; piece++) {

                this.addSlot(new MovableSlot(
                        customArmorHandler,
                        (set * 4) + piece,
                        -2000,
                        -2000
                ) {

                    @Override
                    public boolean mayPlace(ItemStack stack) {

                        if (currentSet >= getConjuntosActivos()) {
                            return false;
                        }

                        return stack.getItem() instanceof ArmorItem;
                    }

                    @Override
                    public boolean isActive() {

                        return currentSet < getConjuntosActivos();
                    }
                });
            }
        }

        // Inventario
        for (int r = 0; r < 3; r++) {

            for (int c = 0; c < 9; c++) {

                this.addSlot(new Slot(
                        playerInventory,
                        c + r * 9 + 9,
                        8 + c * 18,
                        116 + r * 18
                ));
            }
        }

        // Hotbar
        for (int c = 0; c < 9; c++) {

            this.addSlot(new Slot(
                    playerInventory,
                    c,
                    8 + c * 18,
                    174
            ));
        }
    }

    public int getConjuntosActivos() {

        int sets = this.player.getData(ModAttachments.ACTIVE_SETS);

        if (sets < 1) {
            sets = 1;
        }

        return sets;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }
}