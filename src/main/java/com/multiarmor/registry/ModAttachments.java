package com.multiarmor.registry;

import com.multiarmor.MultiArmor;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, MultiArmor.MODID);

    // 10 conjuntos máximos * 4 piezas = 40 slots en total
    public static final Supplier<AttachmentType<ItemStackHandler>> CUSTOM_ARMOR = ATTACHMENTS.register(
            "custom_armor",
            () -> AttachmentType.serializable(() -> new ItemStackHandler(40)).build()
    );

    // Guarda cuántos conjuntos tiene activos este jugador (por defecto 2)
    public static final Supplier<AttachmentType<Integer>> ACTIVE_SETS = ATTACHMENTS.register(
            "active_sets",
            () -> AttachmentType.builder(() -> 2)
                    .serialize(com.mojang.serialization.Codec.INT)
                    .build()
    );
}