package com.zanpro.enhancedcore.mixin.peaceful;

import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Mob.class})
public abstract class NamedHostileDespawnMixin {
    @Inject(
        method = {"checkDespawn()V"},
        at = {@At("HEAD")},
        cancellable = true
    )
    private void nonametagpeaceful$keepNamedHostiles(CallbackInfo ci) {
        Mob self = (Mob)(Object)this;
        if (self instanceof Monster) {
            if (self.hasCustomName()) {
                ci.cancel();
            } else if (self.level().getDifficulty() == Difficulty.PEACEFUL) {
                self.discard();
                ci.cancel();
            }
        }
    }

    @Inject(
        method = {"tick()V"},
        at = {@At("HEAD")},
        cancellable = true
    )
    private void nonametagpeaceful$removeUnnamedHostilesInPeaceful(CallbackInfo ci) {
        Mob self = (Mob)(Object)this;
        if (self instanceof Monster && !self.hasCustomName() && self.level().getDifficulty() == Difficulty.PEACEFUL) {
            self.discard();
            ci.cancel();
        }
    }
}
