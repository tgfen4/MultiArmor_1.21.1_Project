package com.multiarmor;

import com.multiarmor.registry.ModAttachments;
import com.multiarmor.registry.ModMenus;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(MultiArmor.MODID)
public class MultiArmor {
    public static final String MODID = "multiarmor";

    public MultiArmor(IEventBus modEventBus) {
        // Registramos los menús (esto ya lo tenías)
        ModMenus.MENUS.register(modEventBus);

        // ¡NUEVO! Registramos el guardado de inventario del jugador
        ModAttachments.ATTACHMENTS.register(modEventBus);
    }
}