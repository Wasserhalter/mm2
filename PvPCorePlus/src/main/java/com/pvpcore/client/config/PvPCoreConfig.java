package com.pvpcore.client.config;

import java.util.ArrayList;
import java.util.List;

public class PvPCoreConfig {
    private List<String> enabledMods;
    private List<String> favoriteMods;
    private boolean autoSaveConfig;
    private boolean showPerformanceOverlay;
    private boolean enableExperimentalFeatures;
    private String theme;
    private int maxFavorites;
    private boolean enableModpackSync;
    private List<String> trustedModpackSources;
    
    public PvPCoreConfig() {
        // Default values
        this.enabledMods = new ArrayList<>();
        this.favoriteMods = new ArrayList<>();
        this.autoSaveConfig = true;
        this.showPerformanceOverlay = true;
        this.enableExperimentalFeatures = false;
        this.theme = "default";
        this.maxFavorites = 10;
        this.enableModpackSync = false;
        this.trustedModpackSources = new ArrayList<>();
        
        // Add some default trusted sources
        this.trustedModpackSources.add("https://modrinth.com");
        this.trustedModpackSources.add("https://curseforge.com");
    }
    
    // Getters
    public List<String> getEnabledMods() { return enabledMods; }
    public List<String> getFavoriteMods() { return favoriteMods; }
    public boolean isAutoSaveConfig() { return autoSaveConfig; }
    public boolean isShowPerformanceOverlay() { return showPerformanceOverlay; }
    public boolean isEnableExperimentalFeatures() { return enableExperimentalFeatures; }
    public String getTheme() { return theme; }
    public int getMaxFavorites() { return maxFavorites; }
    public boolean isEnableModpackSync() { return enableModpackSync; }
    public List<String> getTrustedModpackSources() { return trustedModpackSources; }
    
    // Setters
    public void setEnabledMods(List<String> enabledMods) { this.enabledMods = enabledMods; }
    public void setFavoriteMods(List<String> favoriteMods) { this.favoriteMods = favoriteMods; }
    public void setAutoSaveConfig(boolean autoSaveConfig) { this.autoSaveConfig = autoSaveConfig; }
    public void setShowPerformanceOverlay(boolean showPerformanceOverlay) { this.showPerformanceOverlay = showPerformanceOverlay; }
    public void setEnableExperimentalFeatures(boolean enableExperimentalFeatures) { this.enableExperimentalFeatures = enableExperimentalFeatures; }
    public void setTheme(String theme) { this.theme = theme; }
    public void setMaxFavorites(int maxFavorites) { this.maxFavorites = maxFavorites; }
    public void setEnableModpackSync(boolean enableModpackSync) { this.enableModpackSync = enableModpackSync; }
    public void setTrustedModpackSources(List<String> trustedModpackSources) { this.trustedModpackSources = trustedModpackSources; }
    
    // Utility methods
    public void addEnabledMod(String modId) {
        if (!enabledMods.contains(modId)) {
            enabledMods.add(modId);
        }
    }
    
    public void removeEnabledMod(String modId) {
        enabledMods.remove(modId);
    }
    
    public void addFavoriteMod(String modId) {
        if (!favoriteMods.contains(modId) && favoriteMods.size() < maxFavorites) {
            favoriteMods.add(modId);
        }
    }
    
    public void removeFavoriteMod(String modId) {
        favoriteMods.remove(modId);
    }
    
    public void addTrustedSource(String source) {
        if (!trustedModpackSources.contains(source)) {
            trustedModpackSources.add(source);
        }
    }
    
    public void removeTrustedSource(String source) {
        trustedModpackSources.remove(source);
    }
    
    public boolean isModEnabled(String modId) {
        return enabledMods.contains(modId);
    }
    
    public boolean isModFavorite(String modId) {
        return favoriteMods.contains(modId);
    }
    
    public boolean isSourceTrusted(String source) {
        return trustedModpackSources.contains(source);
    }
}
