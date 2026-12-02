package com.zanpro.enhancedcore.mixin.removetooexpensive;

import com.zanpro.enhancedcore.removetooexpensive.AnvilCostLimit;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin({AnvilMenu.class})
public abstract class AnvilMenuMixin {
    @Unique
    private ItemStack removetooexpensive$leftInput() {
        return ((AbstractContainerMenu)(Object)this).getSlot(0).getItem();
    }

    @ModifyArg(
        method = {"createResult()V"},
        at = {@At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/inventory/DataSlot;set(I)V"
        )},
        index = 0
    )
    private int removetooexpensive$capLevelCost(int levelCost) {
        return AnvilCostLimit.capCost(this.removetooexpensive$leftInput(), levelCost);
    }

    @ModifyConstant(
        method = {"createResult()V"},
        constant = {@Constant(
            intValue = 40,
            ordinal = 2
        )}
    )
    private int removetooexpensive$raiseLimit(int vanillaLimit) {
        return AnvilCostLimit.tooExpensiveLimit(this.removetooexpensive$leftInput());
    }
}
