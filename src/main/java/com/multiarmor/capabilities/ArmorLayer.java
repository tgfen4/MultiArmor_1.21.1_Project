package com.multiarmor.capabilities;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import java.util.List;

public class ArmorLayer {
    public static final Codec<ArmorLayer> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("layer_index").forGetter(ArmorLayer::getLayerIndex),
            ItemStack.OPTIONAL_CODEC.listOf().fieldOf("stacks").forGetter(layer -> layer.stacks)
    ).apply(instance, ArmorLayer::new));

    private final int layerIndex;
    private final NonNullList<ItemStack> stacks;

    public ArmorLayer(int layerIndex) {
        this.layerIndex = layerIndex;
        this.stacks = NonNullList.withSize(4, ItemStack.EMPTY);
    }

    private ArmorLayer(int layerIndex, List<ItemStack> stacks) {
        this.layerIndex = layerIndex;
        this.stacks = NonNullList.withSize(4, ItemStack.EMPTY);
        for (int i = 0; i < Math.min(stacks.size(), 4); i++) {
            this.stacks.set(i, stacks.get(i));
        }
    }

    public int getLayerIndex() { return layerIndex; }
    public NonNullList<ItemStack> getStacks() { return stacks; }
    public ItemStack getStackInSlot(int slot) { return stacks.get(slot); }
    public void setStackInSlot(int slot, ItemStack stack) { stacks.set(slot, stack); }
}
