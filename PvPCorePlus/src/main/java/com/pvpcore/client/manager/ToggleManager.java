package com.pvpcore.client.manager;

import com.pvpcore.client.config.PvPCoreConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

/**
 * Manages the global toggle status for PvP Core+ features.
 * This class provides a centralized way to check if specific features
 * should be executed or not based on user preferences and system state.
 */
public class ToggleManager {
    private static final Logger LOGGER = LoggerFactory.getLogger(ToggleManager.class);
    
    // Global system toggle
    private volatile boolean systemEnabled = true;
    
    // Individual feature toggles
    private final Map<String, Boolean> featureToggles = new ConcurrentHashMap<>();
    
    // Performance monitoring toggle
    private volatile boolean performanceMonitoringEnabled = true;
    
    // Mod management toggle
    private volatile boolean modManagementEnabled = true;
    
    // Configuration editing toggle
    private volatile boolean configEditingEnabled = true;
    
    // Experimental features toggle
    private volatile boolean experimentalFeaturesEnabled = false;
    
    // Event processing toggle
    private volatile boolean eventProcessingEnabled = true;
    
    // GUI rendering toggle
    private volatile boolean guiRenderingEnabled = true;
    
    public ToggleManager() {
        initializeDefaultToggles();
        LOGGER.info("ToggleManager initialized with default settings");
    }
    
    private void initializeDefaultToggles() {
        // Core features
        featureToggles.put("performance_monitoring", true);
        featureToggles.put("mod_management", true);
        featureToggles.put("config_editing", true);
        featureToggles.put("gui_rendering", true);
        
        // Advanced features
        featureToggles.put("experimental_features", false);
        featureToggles.put("event_processing", true);
        featureToggles.put("auto_save", true);
        featureToggles.put("modpack_sync", false);
        
        // PvP-specific features
        featureToggles.put("keystrokes_display", true);
        featureToggles.put("performance_overlay", true);
        featureToggles.put("mod_status_display", true);
        featureToggles.put("fps_counter", true);
        featureToggles.put("ping_display", true);
    }
    
    /**
     * Check if the entire system is enabled
     */
    public boolean isSystemEnabled() {
        return systemEnabled;
    }
    
    /**
     * Toggle the entire system on/off
     */
    public void toggleSystem() {
        systemEnabled = !systemEnabled;
        LOGGER.info("System toggled to: {}", systemEnabled ? "ENABLED" : "DISABLED");
    }
    
    /**
     * Enable/disable the entire system
     */
    public void setSystemEnabled(boolean enabled) {
        systemEnabled = enabled;
        LOGGER.info("System set to: {}", enabled ? "ENABLED" : "DISABLED");
    }
    
    /**
     * Check if a specific feature is enabled
     * This method respects the global system toggle
     */
    public boolean isFeatureEnabled(String featureName) {
        if (!systemEnabled) {
            return false;
        }
        return featureToggles.getOrDefault(featureName, false);
    }
    
    /**
     * Toggle a specific feature
     */
    public void toggleFeature(String featureName) {
        boolean current = featureToggles.getOrDefault(featureName, false);
        featureToggles.put(featureName, !current);
        LOGGER.info("Feature '{}' toggled to: {}", featureName, !current ? "ENABLED" : "DISABLED");
    }
    
    /**
     * Set a specific feature's enabled state
     */
    public void setFeatureEnabled(String featureName, boolean enabled) {
        featureToggles.put(featureName, enabled);
        LOGGER.info("Feature '{}' set to: {}", featureName, enabled ? "ENABLED" : "DISABLED");
    }
    
    /**
     * Check if performance monitoring is enabled
     */
    public boolean isPerformanceMonitoringEnabled() {
        return systemEnabled && performanceMonitoringEnabled;
    }
    
    /**
     * Set performance monitoring enabled state
     */
    public void setPerformanceMonitoringEnabled(boolean enabled) {
        performanceMonitoringEnabled = enabled;
        LOGGER.info("Performance monitoring set to: {}", enabled ? "ENABLED" : "DISABLED");
    }
    
    /**
     * Check if mod management is enabled
     */
    public boolean isModManagementEnabled() {
        return systemEnabled && modManagementEnabled;
    }
    
    /**
     * Set mod management enabled state
     */
    public void setModManagementEnabled(boolean enabled) {
        modManagementEnabled = enabled;
        LOGGER.info("Mod management set to: {}", enabled ? "ENABLED" : "DISABLED");
    }
    
    /**
     * Check if configuration editing is enabled
     */
    public boolean isConfigEditingEnabled() {
        return systemEnabled && configEditingEnabled;
    }
    
    /**
     * Set configuration editing enabled state
     */
    public void setConfigEditingEnabled(boolean enabled) {
        configEditingEnabled = enabled;
        LOGGER.info("Configuration editing set to: {}", enabled ? "ENABLED" : "DISABLED");
    }
    
    /**
     * Check if experimental features are enabled
     */
    public boolean isExperimentalFeaturesEnabled() {
        return systemEnabled && experimentalFeaturesEnabled;
    }
    
    /**
     * Set experimental features enabled state
     */
    public void setExperimentalFeaturesEnabled(boolean enabled) {
        experimentalFeaturesEnabled = enabled;
        LOGGER.info("Experimental features set to: {}", enabled ? "ENABLED" : "DISABLED");
    }
    
    /**
     * Check if event processing is enabled
     */
    public boolean isEventProcessingEnabled() {
        return systemEnabled && eventProcessingEnabled;
    }
    
    /**
     * Set event processing enabled state
     */
    public void setEventProcessingEnabled(boolean enabled) {
        eventProcessingEnabled = enabled;
        LOGGER.info("Event processing set to: {}", enabled ? "ENABLED" : "DISABLED");
    }
    
    /**
     * Check if GUI rendering is enabled
     */
    public boolean isGuiRenderingEnabled() {
        return systemEnabled && guiRenderingEnabled;
    }
    
    /**
     * Set GUI rendering enabled state
     */
    public void setGuiRenderingEnabled(boolean enabled) {
        guiRenderingEnabled = enabled;
        LOGGER.info("GUI rendering set to: {}", enabled ? "ENABLED" : "DISABLED");
    }
    
    /**
     * Get all available feature names
     */
    public Set<String> getAvailableFeatures() {
        return new HashSet<>(featureToggles.keySet());
    }
    
    /**
     * Get the current state of all features
     */
    public Map<String, Boolean> getAllFeatureStates() {
        return new ConcurrentHashMap<>(featureToggles);
    }
    
    /**
     * Reset all features to their default states
     */
    public void resetToDefaults() {
        initializeDefaultToggles();
        LOGGER.info("All feature toggles reset to defaults");
    }
    
    /**
     * Load toggle states from configuration
     */
    public void loadFromConfig(PvPCoreConfig config) {
        // This will be implemented when we add toggle persistence to config
        LOGGER.info("Loading toggle states from configuration");
    }
    
    /**
     * Save toggle states to configuration
     */
    public void saveToConfig(PvPCoreConfig config) {
        // This will be implemented when we add toggle persistence to config
        LOGGER.info("Saving toggle states to configuration");
    }
    
    /**
     * Get a summary of the current toggle status
     */
    public String getToggleStatusSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("System: ").append(systemEnabled ? "ENABLED" : "DISABLED").append("\n");
        summary.append("Performance Monitoring: ").append(performanceMonitoringEnabled ? "ENABLED" : "DISABLED").append("\n");
        summary.append("Mod Management: ").append(modManagementEnabled ? "ENABLED" : "DISABLED").append("\n");
        summary.append("Config Editing: ").append(configEditingEnabled ? "ENABLED" : "DISABLED").append("\n");
        summary.append("Experimental Features: ").append(experimentalFeaturesEnabled ? "ENABLED" : "DISABLED").append("\n");
        summary.append("Event Processing: ").append(eventProcessingEnabled ? "ENABLED" : "DISABLED").append("\n");
        summary.append("GUI Rendering: ").append(guiRenderingEnabled ? "ENABLED" : "DISABLED");
        
        return summary.toString();
    }
}
