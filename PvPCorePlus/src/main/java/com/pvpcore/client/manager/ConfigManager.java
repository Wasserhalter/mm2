        
        package com.pvpcore.client.manager;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.pvpcore.client.config.PvPCoreConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ConfigManager {
    private static final Logger LOGGER = LoggerFactory.getLogger(ConfigManager.class);
    private static final String CONFIG_FILE = "pvpcore-config.json";
    
    private final Gson gson;
    private PvPCoreConfig config;
    private final Path configPath;
    
    public ConfigManager() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        this.configPath = Paths.get("config", CONFIG_FILE);
        loadConfig();
    }
    
    private void loadConfig() {
        try {
            if (Files.exists(configPath)) {
                try (FileReader reader = new FileReader(configPath.toFile())) {
                    config = gson.fromJson(reader, PvPCoreConfig.class);
                    LOGGER.info("Loaded configuration from {}", configPath);
                }
            } else {
                // Create default config
                config = new PvPCoreConfig();
                saveConfig();
                LOGGER.info("Created default configuration");
            }
        } catch (Exception e) {
            LOGGER.error("Failed to load configuration, using defaults", e);
            config = new PvPCoreConfig();
        }
    }
    
    public void saveConfig() {
        try {
            // Ensure config directory exists
            Path configDir = configPath.getParent();
            if (!Files.exists(configDir)) {
                Files.createDirectories(configDir);
            }
            
            try (FileWriter writer = new FileWriter(configPath.toFile())) {
                gson.toJson(config, writer);
                LOGGER.info("Saved configuration to {}", configPath);
            }
        } catch (IOException e) {
            LOGGER.error("Failed to save configuration", e);
        }
    }
    
    public PvPCoreConfig getConfig() {
        return config;
    }
    
    public void updateConfig(PvPCoreConfig newConfig) {
        this.config = newConfig;
        saveConfig();
    }
    
    public void resetToDefaults() {
        this.config = new PvPCoreConfig();
        saveConfig();
        LOGGER.info("Configuration reset to defaults");
    }
    
    public boolean isModEnabled(String modId) {
        return config.getEnabledMods().contains(modId);
    }
    
    public void setModEnabled(String modId, boolean enabled) {
        // Check if configuration editing is enabled before proceeding
        if (!isConfigEditingEnabled()) {
            LOGGER.warn("Configuration editing is disabled, cannot modify mod: {}", modId);
            return;
        }
        
        if (enabled) {
            if (!config.getEnabledMods().contains(modId)) {
                config.getEnabledMods().add(modId);
            }
        } else {
            config.getEnabledMods().remove(modId);
        }
        saveConfig();
    }
    
    /**
     * Check if configuration editing is enabled
     */
    private boolean isConfigEditingEnabled() {
        try {
            // Get the toggle manager from the main client class
            com.pvpcore.client.PvPCorePlusClient.getToggleManager();
            return com.pvpcore.client.PvPCorePlusClient.getToggleManager().isConfigEditingEnabled();
        } catch (Exception e) {
            // If toggle manager is not available, default to enabled
            LOGGER.warn("Toggle manager not available, defaulting to enabled: {}", e.getMessage());
            return true;
        }
    }
    
    public void addFavoriteMod(String modId) {
        if (!config.getFavoriteMods().contains(modId)) {
            config.getFavoriteMods().add(modId);
            saveConfig();
        }
    }
    
    public void removeFavoriteMod(String modId) {
        if (config.getFavoriteMods().remove(modId)) {
            saveConfig();
        }
    }
    
    public boolean isModFavorite(String modId) {
        return config.getFavoriteMods().contains(modId);
    }
}
