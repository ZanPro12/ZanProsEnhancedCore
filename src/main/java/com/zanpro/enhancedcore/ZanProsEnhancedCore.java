package com.zanpro.enhancedcore;

import com.zanpro.enhancedcore.debugstick.SurvivalDebugStickMod;
import com.zanpro.enhancedcore.moveablespawners.MoveableSpawners;
import com.zanpro.enhancedcore.verticalstairs.VerticalStairsAndSlabsMod;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ZanProsEnhancedCore implements ModInitializer {
    public static final String MOD_ID = "zanpros_enhanced_core";
    public static final Logger LOGGER = LoggerFactory.getLogger("ZanPro's Enhanced Core");

    @Override
    public void onInitialize() {
        SurvivalDebugStickMod.initialize();
        MoveableSpawners.initialize();
        VerticalStairsAndSlabsMod.initialize();
        LOGGER.info("ZanPro's Enhanced Core loaded");
    }
}
