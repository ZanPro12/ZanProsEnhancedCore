package com.zanpro.enhancedcore.mixin.peaceful;

import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({EntityType.class})
public abstract class PeacefulEntityTypeBypassMixin {
    @Inject(
        method = {"isAllowedInPeaceful()Z"},
        at = {@At("HEAD")},
        cancellable = true
    )
    private void removenametaggedpeacefuldespawn$allowCreationSoNamedEntitiesCanBeChecked(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }
}
