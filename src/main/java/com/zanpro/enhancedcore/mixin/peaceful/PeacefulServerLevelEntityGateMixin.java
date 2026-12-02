package com.zanpro.enhancedcore.mixin.peaceful;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ServerLevel.class})
public abstract class PeacefulServerLevelEntityGateMixin {
    @Inject(
        method = {"addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z"},
        at = {@At("HEAD")},
        cancellable = true
    )
    private void removenametaggedpeacefuldespawn$blockUnnamedHostilesAddFresh(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (this.removenametaggedpeacefuldespawn$shouldBlockInPeaceful(entity)) {
            entity.discard();
            cir.setReturnValue(false);
        }
    }

    @Inject(
        method = {"addFreshEntityWithPassengers(Lnet/minecraft/world/entity/Entity;)Z"},
        at = {@At("HEAD")},
        cancellable = true,
        require = 0
    )
    private void removenametaggedpeacefuldespawn$blockUnnamedHostilesAddWithPassengersReturn(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (this.removenametaggedpeacefuldespawn$shouldBlockInPeaceful(entity)) {
            entity.discard();
            cir.setReturnValue(false);
        }
    }

    @Inject(
        method = {"addFreshEntityWithPassengers(Lnet/minecraft/world/entity/Entity;)V"},
        at = {@At("HEAD")},
        cancellable = true,
        require = 0
    )
    private void removenametaggedpeacefuldespawn$blockUnnamedHostilesAddWithPassengersVoid(Entity entity, CallbackInfo ci) {
        if (this.removenametaggedpeacefuldespawn$shouldBlockInPeaceful(entity)) {
            entity.discard();
            ci.cancel();
        }
    }

    @Inject(
        method = {"tryAddFreshEntityWithPassengers(Lnet/minecraft/world/entity/Entity;)V"},
        at = {@At("HEAD")},
        cancellable = true,
        require = 0
    )
    private void removenametaggedpeacefuldespawn$blockUnnamedHostilesTryAddWithPassengersVoid(Entity entity, CallbackInfo ci) {
        if (this.removenametaggedpeacefuldespawn$shouldBlockInPeaceful(entity)) {
            entity.discard();
            ci.cancel();
        }
    }

    @Inject(
        method = {"tryAddFreshEntityWithPassengers(Lnet/minecraft/world/entity/Entity;)Z"},
        at = {@At("HEAD")},
        cancellable = true,
        require = 0
    )
    private void removenametaggedpeacefuldespawn$blockUnnamedHostilesTryAddWithPassengersReturn(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (this.removenametaggedpeacefuldespawn$shouldBlockInPeaceful(entity)) {
            entity.discard();
            cir.setReturnValue(false);
        }
    }

    @Unique
    private boolean removenametaggedpeacefuldespawn$shouldBlockInPeaceful(Entity entity) {
        ServerLevel level = (ServerLevel)(Object)this;
        return level.getDifficulty() == Difficulty.PEACEFUL && entity.getType().getCategory() == MobCategory.MONSTER && !entity.hasCustomName();
    }
}
