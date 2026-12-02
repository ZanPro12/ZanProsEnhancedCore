package com.zanpro.enhancedcore.debugstick;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ModComponents {
    public static final DataComponentType<Integer> SELECTED_PROPERTY_INDEX = (DataComponentType<Integer>)Registry.register(
        BuiltInRegistries.DATA_COMPONENT_TYPE,
        Identifier.fromNamespaceAndPath("survivaldebugstick", "selected_property_index"),
        DataComponentType.<Integer>builder().persistent(Codec.INT).build()
    );

    private ModComponents() {
    }

    public static void initialize() {
    }
}
