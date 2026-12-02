package com.zanpro.enhancedcore.moveablespawners;

import java.util.Optional;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.PlayerPickItemEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents.After;
import net.fabricmc.fabric.api.event.player.PlayerPickItemEvents.PickItemFromBlock;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MoveableSpawners {
    public static final String MOD_ID = "moveablespawners";
    private static final Logger LOGGER = LoggerFactory.getLogger("ZanPro's Enhanced Core/Moveable Spawners");

    private MoveableSpawners() {
    }

    public static void initialize() {
        ModItems.initialize();
        PlayerBlockBreakEvents.AFTER.register((After)(level, player, pos, state, blockEntity) -> {
            if (!level.isClientSide() && !player.isCreative()) {
                if (isMobSpawner(state)) {
                    ItemStack tool = player.getMainHandItem();
                    if (canPickupSpawner(tool)) {
                        ItemStack drop = createSpawnerDrop(blockEntity, level);
                        Block.popResource(level, pos, drop);
                    }
                }
            }
        });
        PlayerPickItemEvents.BLOCK.register((PickItemFromBlock)(player, pos, state, requestIncludeData) -> {
            if (!isMobSpawner(state)) {
                return null;
            } else {
                BlockEntity blockEntity = player.level().getBlockEntity(pos);
                return createTypedSpawnerStack(blockEntity, player.level()).orElse(null);
            }
        });
    }

    public static boolean isMobSpawner(BlockState state) {
        return state.is(Blocks.SPAWNER);
    }

    public static boolean canPickupSpawner(ItemStack stack) {
        return isAllowedPickaxe(stack) && hasSilkTouch(stack);
    }

    public static boolean isAllowedPickaxe(ItemStack stack) {
        Item item = stack.getItem();
        return item == Items.DIAMOND_PICKAXE || item == Items.NETHERITE_PICKAXE;
    }

    public static boolean hasSilkTouch(ItemStack stack) {
        for (Holder<Enchantment> enchantment : stack.getEnchantments().keySet()) {
            if (enchantment.is(Enchantments.SILK_TOUCH)) {
                return true;
            }
        }

        return false;
    }

    public static ItemStack createSpawnerDrop(BlockEntity blockEntity, LevelReader level) {
        return createTypedSpawnerStack(blockEntity, level).orElseGet(() -> new ItemStack(Blocks.SPAWNER));
    }

    public static Optional<ItemStack> createTypedSpawnerStack(BlockEntity blockEntity, LevelReader level) {
        if (blockEntity == null) {
            return Optional.empty();
        } else {
            try {
                Optional<EntityType<?>> entityType = readSpawnerEntityType(blockEntity, level);
                if (entityType.isPresent()) {
                    return ModItems.createSpawnerStack(entityType.get());
                }
            } catch (Exception e) {
                LOGGER.warn("Could not read spawner mob type. Using a plain spawner instead.", e);
            }

            return Optional.empty();
        }
    }

    private static Optional<EntityType<?>> readSpawnerEntityType(BlockEntity blockEntity, LevelReader level) {
        CompoundTag data = blockEntity.saveCustomOnly(level.registryAccess());
        Optional<String> entityId = readSpawnerEntityId(data);
        return entityId.flatMap(MoveableSpawners::findEntityType).filter(ModItems::hasSpawnerItemFor);
    }

    private static Optional<EntityType<?>> findEntityType(String entityId) {
        Identifier identifier = Identifier.tryParse(entityId);
        return identifier == null ? Optional.empty() : Optional.ofNullable((EntityType<?>)BuiltInRegistries.ENTITY_TYPE.getValue(identifier));
    }

    private static Optional<String> readSpawnerEntityId(CompoundTag data) {
        Optional<CompoundTag> spawnData = data.getCompound("SpawnData");
        if (spawnData.isPresent()) {
            Optional<CompoundTag> entity = spawnData.get().getCompound("entity");
            if (entity.isPresent()) {
                Optional<String> id = entity.get().getString("id");
                if (id.isPresent() && !id.get().isBlank()) {
                    return id;
                }
            }
        }

        Optional<String> legacyId = data.getString("EntityId");
        return legacyId.isPresent() && !legacyId.get().isBlank() ? legacyId : Optional.empty();
    }
}
