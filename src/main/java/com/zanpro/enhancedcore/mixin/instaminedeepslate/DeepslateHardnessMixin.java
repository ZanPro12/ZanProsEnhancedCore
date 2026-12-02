package com.zanpro.enhancedcore.mixin.instaminedeepslate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({BlockStateBase.class})
public abstract class DeepslateHardnessMixin {
    @Unique
    private static final float INSTAMINEDEEPSLATE_STONE_DESTROY_SPEED = 1.5F;

    @Inject(
        method = {"getDestroySpeed(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)F"},
        at = {@At("HEAD")},
        cancellable = true
    )
    private void instaminedeepslate$useStoneDestroySpeed(BlockGetter level, BlockPos pos, CallbackInfoReturnable<Float> cir) {
        BlockState state = (BlockState)(Object)this;
        Block block = state.getBlock();
        Identifier id = BuiltInRegistries.BLOCK.getKey(block);
        if ("minecraft".equals(id.getNamespace())) {
            String path = id.getPath();
            if (path.contains("deepslate") && !path.contains("_ore") && !path.equals("reinforced_deepslate")) {
                cir.setReturnValue(1.5F);
            }
        }
    }
}
