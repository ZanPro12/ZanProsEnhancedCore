package com.zanpro.enhancedcore.debugstick;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class SurvivalDebugStickClient {
    private boolean attackWasDown = false;
    private boolean useWasDown = false;

    public void register() {
        ClientTickEvents.END_CLIENT_TICK.register(this::onEndClientTick);
    }

    private void onEndClientTick(Minecraft client) {
        boolean attackDown = client.options.keyAttack.isDown();
        boolean useDown = client.options.keyUse.isDown();

        try {
            if (client.player == null || client.level == null) {
                return;
            }

            ItemStack stack = client.player.getMainHandItem();
            if (!(stack.getItem() instanceof SurvivalDebugStickItem)) {
                return;
            }

            if (!(client.hitResult instanceof BlockHitResult blockHit) || client.hitResult.getType() != Type.BLOCK) {
                return;
            }

            if (attackDown && !this.attackWasDown) {
                ClientPlayNetworking.send(new DebugStickActionC2SPayload(blockHit.getBlockPos(), false, client.player.isShiftKeyDown()));
            }

            if (useDown && !this.useWasDown) {
                ClientPlayNetworking.send(new DebugStickActionC2SPayload(blockHit.getBlockPos(), true, client.player.isShiftKeyDown()));
            }
        } finally {
            this.attackWasDown = attackDown;
            this.useWasDown = useDown;
        }
    }
}
