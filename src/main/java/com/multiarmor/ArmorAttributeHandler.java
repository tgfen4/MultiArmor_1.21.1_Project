package com.multiarmor;

import com.multiarmor.registry.ModAttachments;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.items.ItemStackHandler;

@EventBusSubscriber(modid = MultiArmor.MODID, bus = EventBusSubscriber.Bus.GAME)
public class ArmorAttributeHandler {

    private static final ResourceLocation ARMOR_MOD_ID = ResourceLocation.fromNamespaceAndPath(MultiArmor.MODID, "custom_armor_bonus");
    private static final ResourceLocation TOUGHNESS_MOD_ID = ResourceLocation.fromNamespaceAndPath(MultiArmor.MODID, "custom_armor_toughness_bonus");
    private static final ResourceLocation KNOCKBACK_MOD_ID = ResourceLocation.fromNamespaceAndPath(MultiArmor.MODID, "custom_armor_knockback_bonus");

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) { // Usa la subclase .Post para evitar el crash
        Player player = event.getEntity();

        if (player.level().isClientSide) return;

        double totalArmor = 0;
        double totalToughness = 0;
        double totalKnockbackRes = 0;

        ItemStackHandler handler = player.getData(ModAttachments.CUSTOM_ARMOR);
        for (int i = 0; i < handler.getSlots(); i++) {
            ItemStack stack = handler.getStackInSlot(i);

            if (!stack.isEmpty() && stack.getItem() instanceof ArmorItem armorItem) {
                totalArmor += armorItem.getDefense();
                totalToughness += armorItem.getToughness();
                totalKnockbackRes += armorItem.getMaterial().value().knockbackResistance();
            }
        }

        updateAttribute(player, Attributes.ARMOR, ARMOR_MOD_ID, totalArmor);
        updateAttribute(player, Attributes.ARMOR_TOUGHNESS, TOUGHNESS_MOD_ID, totalToughness);
        updateAttribute(player, Attributes.KNOCKBACK_RESISTANCE, KNOCKBACK_MOD_ID, totalKnockbackRes);
    }

    private static void updateAttribute(Player player, net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute> attribute, ResourceLocation modId, double value) {
        AttributeInstance instance = player.getAttribute(attribute);
        if (instance != null) {
            AttributeModifier existing = instance.getModifier(modId);

            if (existing != null) {
                if (existing.amount() != value) {
                    instance.removeModifier(modId);
                    if (value > 0) {
                        instance.addTransientModifier(new AttributeModifier(modId, value, AttributeModifier.Operation.ADD_VALUE));
                    }
                }
            } else if (value > 0) {
                instance.addTransientModifier(new AttributeModifier(modId, value, AttributeModifier.Operation.ADD_VALUE));
            }
        }
    }
}