package com.multiarmor.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.multiarmor.MultiArmor;
import com.multiarmor.menu.MultiArmorMenu;
import com.multiarmor.registry.ModAttachments;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber(modid = MultiArmor.MODID, bus = EventBusSubscriber.Bus.GAME)
public class MultiArmorCommand {

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        register(event.getDispatcher());
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("multiarmor")

                // /multiarmor slots <cantidad>
                .then(Commands.literal("slots")
                        .then(Commands.argument("amount", IntegerArgumentType.integer(1, 10))
                                .executes(context -> {
                                    int amount = IntegerArgumentType.getInteger(context, "amount");
                                    ServerPlayer player = context.getSource().getPlayerOrException();

                                    // Limitar al máximo configurado
                                    // DESPUÉS:
                                    int clamped = Math.min(amount, 10);

                                    // Guardar en el attachment del jugador
                                    player.setData(ModAttachments.ACTIVE_SETS, clamped);

                                    context.getSource().sendSuccess(() ->
                                            Component.literal("Conjuntos de armadura activos: " + clamped), true);
                                    return clamped;
                                })
                        )
                )

                // /multiarmor open
                .then(Commands.literal("open")
                        .executes(context -> {
                            ServerPlayer player = context.getSource().getPlayerOrException();
                            player.openMenu(new SimpleMenuProvider(
                                    (id, inv, p) -> new MultiArmorMenu(id, inv),
                                    Component.literal("Multi Armor Slots")
                            ));
                            return 1;
                        })
                )
        );
    }
}