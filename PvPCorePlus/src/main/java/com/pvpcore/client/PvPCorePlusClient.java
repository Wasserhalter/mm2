package com.pvpcore.client;

import com.pvpcore.client.manager.ModManager;
import com.pvpcore.client.manager.PerformanceManager;
import com.pvpcore.client.manager.ConfigManager;
import com.pvpcore.client.manager.ToggleManager;
import net.fabricmc.api.ClientModInitializer;
// import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
// import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
// import net.minecraft.client.option.KeyBinding;
// import net.minecraft.client.util.InputUtil;
// import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PvPCorePlusClient implements ClientModInitializer {
    public static final String MOD_ID = "pvp-core-plus";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    
    // private static KeyBinding openMenuKey;
    private static ModManager modManager;
    private static PerformanceManager performanceManager;
    private static ConfigManager configManager;
    private static ToggleManager toggleManager;
    
    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing PvP Core+ Client...");
        
        // Initialize managers
        modManager = new ModManager();
        performanceManager = new PerformanceManager();
        configManager = new ConfigManager();
        toggleManager = new ToggleManager();
        
        // TODO: Re-enable when Fabric API is added back
        // Register key binding (R-SHIFT)
        // openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
        //     "key.pvpcore.openmenu",
        //     InputUtil.Type.KEYSYM,
        //     GLFW.GLFW_KEY_RIGHT_SHIFT,
        //     "category.pvpcore.general"
        // ));
        
        // Register client tick event to check for key press
        // ClientTickEvents.END_CLIENT_TICK.register(client -> {
        //     if (openMenuKey.wasPressed()) {
        //         client.setScreen(new PvPControlCenterScreen());
        //     }
        // });
        
        LOGGER.info("PvP Core+ Client initialized successfully!");
    }
    
    public static ModManager getModManager() {
        return modManager;
    }
    
    public static PerformanceManager getPerformanceManager() {
        return performanceManager;
    }
    
    public static ConfigManager getConfigManager() {
        return configManager;
    }
    
    public static ToggleManager getToggleManager() {
        return toggleManager;
    }
}
