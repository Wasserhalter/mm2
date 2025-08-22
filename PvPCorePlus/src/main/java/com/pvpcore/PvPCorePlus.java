package com.pvpcore;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PvPCorePlus implements ModInitializer {
    public static final String MOD_ID = "pvp-core-plus";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    
    @Override
    public void onInitialize() {
        LOGGER.info("Initializing PvP Core+ Mod...");
        
        // Initialize server-side components here if needed
        
        LOGGER.info("PvP Core+ Mod initialized successfully!");
    }
}
