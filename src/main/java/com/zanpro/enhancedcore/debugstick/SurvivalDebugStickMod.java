package com.zanpro.enhancedcore.debugstick;

import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class SurvivalDebugStickMod {
    public static final String MOD_ID = "survivaldebugstick";

    private SurvivalDebugStickMod() {
    }

    public static void initialize() {
        ModComponents.initialize();
        ModItems.initialize();
        PayloadTypeRegistry.serverboundPlay().register(DebugStickActionC2SPayload.ID, DebugStickActionC2SPayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(DebugStickActionC2SPayload.ID, (payload, context) -> {
            ServerPlayer player = context.player();
            if (!player.isSpectator()) {
                Level level = player.level();
                BlockPos pos = payload.pos();
                if (!(player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > 64.0)) {
                    ItemStack stack = player.getMainHandItem();
                    if (stack.getItem() instanceof SurvivalDebugStickItem debugStickItem) {
                        if (payload.updateValue()) {
                            debugStickItem.handleRightClick(player, level, pos, stack, payload.reverse());
                        } else {
                            debugStickItem.handleLeftClick(player, level, pos, stack, payload.reverse());
                        }
                    }
                }
            }
        });
        AttackBlockCallback.EVENT.register((AttackBlockCallback)(player, level, hand, pos, direction) -> {
            if (player.isSpectator()) {
                return InteractionResult.PASS;
            } else {
                ItemStack stack = player.getItemInHand(hand);
                return (InteractionResult)(stack.getItem() instanceof SurvivalDebugStickItem ? InteractionResult.FAIL : InteractionResult.PASS);
            }
        });
    }
}
