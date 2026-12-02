package com.zanpro.enhancedcore.mixin.removetooexpensive;

import com.zanpro.enhancedcore.removetooexpensive.AnvilCostLimit;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin({AnvilScreen.class})
public abstract class AnvilScreenMixin {
    @ModifyConstant(
        method = {"extractLabels"},
        constant = {@Constant(
            intValue = 40
        )}
    )
    private int removetooexpensive$raiseLabelLimit(int vanillaLimit) {
        return AnvilCostLimit.tooExpensiveLimit(((AnvilMenu)((AnvilScreen)(Object)this).getMenu()).getSlot(0).getItem());
    }
}
