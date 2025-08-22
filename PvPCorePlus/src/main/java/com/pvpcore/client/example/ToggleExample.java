package com.pvpcore.client.example;

import com.pvpcore.client.PvPCorePlusClient;
import com.pvpcore.client.manager.ToggleManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Example class demonstrating how toggle status checking works in PvP Core+.
 * This shows the pattern that should be used throughout the system.
 */
public class ToggleExample {
    private static final Logger LOGGER = LoggerFactory.getLogger(ToggleExample.class);
    
    /**
     * Example of a feature that checks toggle status before executing.
     * This is the pattern that should be used for all features.
     */
    public static void executeFeatureIfEnabled(String featureName, Runnable featureCode) {
        try {
            ToggleManager toggleManager = PvPCorePlusClient.getToggleManager();
            
            // Check if the entire system is enabled
            if (!toggleManager.isSystemEnabled()) {
                LOGGER.debug("System is disabled, skipping feature: {}", featureName);
                return;
            }
            
            // Check if the specific feature is enabled
            if (!toggleManager.isFeatureEnabled(featureName)) {
                LOGGER.debug("Feature '{}' is disabled, skipping execution", featureName);
                return;
            }
            
            // Execute the feature code
            LOGGER.debug("Executing feature: {}", featureName);
            featureCode.run();
            
        } catch (Exception e) {
            // If toggle manager is not available, default to enabled
            LOGGER.warn("Toggle manager not available, executing feature by default: {}", featureName);
            featureCode.run();
        }
    }
    
    /**
     * Example of a performance monitoring feature
     */
    public static void monitorPerformance() {
        executeFeatureIfEnabled("performance_monitoring", () -> {
            // This code only runs if performance monitoring is enabled
            LOGGER.info("Performance monitoring is active");
            // ... actual performance monitoring code ...
        });
    }
    
    /**
     * Example of a mod management feature
     */
    public static void manageMods() {
        executeFeatureIfEnabled("mod_management", () -> {
            // This code only runs if mod management is enabled
            LOGGER.info("Mod management is active");
            // ... actual mod management code ...
        });
    }
    
    /**
     * Example of a configuration editing feature
     */
    public static void editConfiguration() {
        executeFeatureIfEnabled("config_editing", () -> {
            // This code only runs if configuration editing is enabled
            LOGGER.info("Configuration editing is active");
            // ... actual configuration editing code ...
        });
    }
    
    /**
     * Example of an experimental feature
     */
    public static void runExperimentalFeature() {
        executeFeatureIfEnabled("experimental_features", () -> {
            // This code only runs if experimental features are enabled
            LOGGER.info("Experimental features are active");
            // ... actual experimental feature code ...
        });
    }
    
    /**
     * Example of a GUI rendering feature
     */
    public static void renderGUI() {
        executeFeatureIfEnabled("gui_rendering", () -> {
            // This code only runs if GUI rendering is enabled
            LOGGER.info("GUI rendering is active");
            // ... actual GUI rendering code ...
        });
    }
    
    /**
     * Example of an event processing feature
     */
    public static void processEvent(String eventType) {
        executeFeatureIfEnabled("event_processing", () -> {
            // This code only runs if event processing is enabled
            LOGGER.info("Processing event: {}", eventType);
            // ... actual event processing code ...
        });
    }
    
    /**
     * Example of checking multiple feature dependencies
     */
    public static void complexFeature() {
        try {
            ToggleManager toggleManager = PvPCorePlusClient.getToggleManager();
            
            // Check system status first
            if (!toggleManager.isSystemEnabled()) {
                LOGGER.debug("System is disabled, skipping complex feature");
                return;
            }
            
            // Check multiple feature dependencies
            if (!toggleManager.isFeatureEnabled("performance_monitoring") ||
                !toggleManager.isFeatureEnabled("mod_management")) {
                LOGGER.debug("Required features not enabled for complex feature");
                return;
            }
            
            // Execute complex feature
            LOGGER.info("Executing complex feature with all dependencies met");
            // ... complex feature code ...
            
        } catch (Exception e) {
            LOGGER.warn("Toggle manager not available, skipping complex feature");
        }
    }
    
    /**
     * Example of conditional feature execution based on toggle state
     */
    public static void conditionalFeature() {
        try {
            ToggleManager toggleManager = PvPCorePlusClient.getToggleManager();
            
            if (!toggleManager.isSystemEnabled()) {
                return;
            }
            
            // Different behavior based on toggle states
            if (toggleManager.isFeatureEnabled("performance_monitoring")) {
                LOGGER.info("Performance monitoring enabled - using detailed metrics");
                // ... detailed performance code ...
            } else {
                LOGGER.info("Performance monitoring disabled - using basic metrics");
                // ... basic performance code ...
            }
            
            if (toggleManager.isFeatureEnabled("experimental_features")) {
                LOGGER.info("Experimental features enabled - showing advanced options");
                // ... advanced options code ...
            } else {
                LOGGER.info("Experimental features disabled - showing basic options");
                // ... basic options code ...
            }
            
        } catch (Exception e) {
            LOGGER.warn("Toggle manager not available, using default behavior");
            // ... default behavior code ...
        }
    }
    
    /**
     * Example of how to handle toggle state changes
     */
    public static void onToggleStateChanged(String featureName, boolean newState) {
        LOGGER.info("Feature '{}' toggled to: {}", featureName, newState ? "ENABLED" : "DISABLED");
        
        // Handle specific feature state changes
        switch (featureName) {
            case "performance_monitoring":
                if (newState) {
                    LOGGER.info("Starting performance monitoring...");
                    // ... start monitoring code ...
                } else {
                    LOGGER.info("Stopping performance monitoring...");
                    // ... stop monitoring code ...
                }
                break;
                
            case "mod_management":
                if (newState) {
                    LOGGER.info("Enabling mod management...");
                    // ... enable mod management code ...
                } else {
                    LOGGER.info("Disabling mod management...");
                    // ... disable mod management code ...
                }
                break;
                
            case "experimental_features":
                if (newState) {
                    LOGGER.info("Enabling experimental features...");
                    // ... enable experimental features code ...
                } else {
                    LOGGER.info("Disabling experimental features...");
                    // ... disable experimental features code ...
                }
                break;
                
            default:
                LOGGER.info("Feature '{}' state changed to: {}", featureName, newState);
                break;
        }
    }
}
