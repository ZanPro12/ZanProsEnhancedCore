package com.zanpro.enhancedcore;

import com.zanpro.enhancedcore.debugstick.SurvivalDebugStickClient;
import net.fabricmc.api.ClientModInitializer;

public class ZanProsEnhancedCoreClient implements ClientModInitializer {
    public void onInitializeClient() {
        new SurvivalDebugStickClient().register();
    }
}
