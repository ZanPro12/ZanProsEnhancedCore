package com.zanpro.enhancedcore.moveablespawners;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item.Properties;

public final class ModItems {
    private static final String VANILLA_NAMESPACE = "minecraft:";
    private static final Map<EntityType<?>, TypedSpawnerItem> SPAWNER_ITEMS = new HashMap<>();

    private ModItems() {
    }

    public static void initialize() {
        for (EntityType<?> entityType : BuiltInRegistries.ENTITY_TYPE) {
            if (shouldCreateSpawnerItem(entityType)) {
                registerSpawnerItem(entityType);
            }
        }
    }

    public static boolean hasSpawnerItemFor(EntityType<?> entityType) {
        return SPAWNER_ITEMS.containsKey(entityType);
    }

    public static Optional<ItemStack> createSpawnerStack(EntityType<?> entityType) {
        TypedSpawnerItem item = SPAWNER_ITEMS.get(entityType);
        return item == null ? Optional.empty() : Optional.of(new ItemStack(item));
    }

    private static boolean shouldCreateSpawnerItem(EntityType<?> entityType) {
        String entityId = EntityType.getKey(entityType).toString();
        return entityId.startsWith("minecraft:") && !entityId.equals("minecraft:player") && entityType.getCategory() != MobCategory.MISC;
    }

    private static void registerSpawnerItem(EntityType<?> entityType) {
        String itemName = getItemName(entityType);
        TypedSpawnerItem item = register(
            itemName, properties -> new TypedSpawnerItem(entityType, properties), new Properties().stacksTo(64).rarity(Rarity.EPIC)
        );
        SPAWNER_ITEMS.put(entityType, item);
    }

    private static String getItemName(EntityType<?> entityType) {
        String entityId = EntityType.getKey(entityType).toString();
        if (entityId.startsWith("minecraft:")) {
            entityId = entityId.substring("minecraft:".length());
        }

        return entityId + "_spawner";
    }

    private static <T extends Item> T register(String name, Function<Properties, T> factory, Properties properties) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("moveablespawners", name));
        T item = (T)factory.apply(properties.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }
}
