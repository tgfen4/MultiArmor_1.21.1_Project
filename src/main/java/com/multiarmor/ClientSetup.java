package com.multiarmor;

import com.multiarmor.client.gui.MultiArmorScreen;
import com.multiarmor.registry.ModMenus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(modid = MultiArmor.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        // Vincula el menú del servidor con la interfaz gráfica del cliente
        event.register(ModMenus.MULTI_ARMOR_MENU.get(), MultiArmorScreen::new);
    }
}