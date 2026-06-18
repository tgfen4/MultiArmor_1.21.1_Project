package com.multiarmor.registry;

import com.multiarmor.MultiArmor;
import com.multiarmor.menu.MultiArmorMenu;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(BuiltInRegistries.MENU, MultiArmor.MODID);

    public static final Supplier<MenuType<MultiArmorMenu>> MULTI_ARMOR_MENU =
            MENUS.register("multiarmor_menu", () -> new MenuType<>(MultiArmorMenu::new, net.minecraft.world.flag.FeatureFlags.DEFAULT_FLAGS));
}