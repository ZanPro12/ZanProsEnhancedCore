package com.zanpro.enhancedcore.removetooexpensive;

import net.minecraft.world.item.ItemStack;

public final class AnvilCostLimit {
    public static final int MAX_LEVEL_COST = 50;
    public static final int VANILLA_LIMIT = 40;

    private AnvilCostLimit() {
    }

    public static boolean usesVanillaRules(ItemStack leftInput) {
        return leftInput.getCount() > 1;
    }

    public static int tooExpensiveLimit(ItemStack leftInput) {
        return usesVanillaRules(leftInput) ? 40 : 51;
    }

    public static int capCost(ItemStack leftInput, int levelCost) {
        return usesVanillaRules(leftInput) ? levelCost : Math.min(levelCost, 50);
    }
}
