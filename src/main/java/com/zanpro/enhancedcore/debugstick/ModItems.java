package com.zanpro.enhancedcore.debugstick;

import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;

public final class ModItems {
    public static final Item DEBUG_STICK = register(
        "debug_stick",
        SurvivalDebugStickItem::new,
        new Properties().stacksTo(1).component(ModComponents.SELECTED_PROPERTY_INDEX, 0).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
    );

    private ModItems() {
    }

    public static void initialize() {
    }

    private static <T extends Item> T register(String name, Function<Properties, T> factory, Properties settings) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("survivaldebugstick", name));
        T item = (T)factory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }
}
