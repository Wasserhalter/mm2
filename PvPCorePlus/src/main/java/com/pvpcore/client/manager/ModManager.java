package com.pvpcore.client.manager;

import com.pvpcore.client.mod.PvPMod;
import com.pvpcore.client.mod.PvPModCategory;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ModManager {
    private static final Logger LOGGER = LoggerFactory.getLogger(ModManager.class);
    
    private final Map<String, PvPMod> installedMods = new ConcurrentHashMap<>();
    private final Map<String, PvPMod> availableMods = new ConcurrentHashMap<>();
    private final List<PvPMod> favoriteMods = new ArrayList<>();
    
    public ModManager() {
        scanInstalledMods();
        populateAvailableMods();
    }
    
    private void scanInstalledMods() {
        LOGGER.info("Scanning for installed PvP mods...");
        
        FabricLoader.getInstance().getAllMods().forEach(modContainer -> {
            String modId = modContainer.getMetadata().getId();
            if (isPvPMod(modId)) {
                PvPMod mod = createPvPMod(modContainer);
                installedMods.put(modId, mod);
                LOGGER.info("Found PvP mod: {} v{}", mod.getName(), mod.getVersion());
            }
        });
        
        LOGGER.info("Found {} installed PvP mods", installedMods.size());
    }
    
    private void populateAvailableMods() {
        // Popular PvP mods that might not be installed
        addAvailableMod("sodium", "Sodium", "Performance optimization", PvPModCategory.PERFORMANCE);
        addAvailableMod("iris", "Iris", "Shader support", PvPModCategory.VISUAL);
        addAvailableMod("replaymod", "ReplayMod", "Record and replay gameplay", PvPModCategory.UTILITY);
        addAvailableMod("essential", "Essential", "Friends and cosmetics", PvPModCategory.SOCIAL);
        addAvailableMod("fabric-capes", "Fabric Capes", "Custom cape support", PvPModCategory.COSMETIC);
        addAvailableMod("keystrokes", "Keystrokes Mod", "Display key presses", PvPModCategory.HUD);
        addAvailableMod("minihud", "MiniHUD", "Minimal HUD elements", PvPModCategory.HUD);
        addAvailableMod("autogg", "AutoGG", "Automatic good game messages", PvPModCategory.UTILITY);
        addAvailableMod("autotip", "AutoTip", "Automatic tipping", PvPModCategory.UTILITY);
        addAvailableMod("autoreconnect", "AutoReconnect", "Automatic reconnection", PvPModCategory.UTILITY);
    }
    
    private void addAvailableMod(String id, String name, String description, PvPModCategory category) {
        if (!installedMods.containsKey(id)) {
            PvPMod mod = new PvPMod(id, name, description, "Not installed", category, false);
            availableMods.put(id, mod);
        }
    }
    
    private boolean isPvPMod(String modId) {
        // Define what constitutes a PvP mod
        String[] pvpModIds = {
            "sodium", "iris", "replaymod", "essential", "fabric-capes",
            "keystrokes", "minihud", "autogg", "autotip", "autoreconnect",
            "armorstatus", "pingdisplay", "fpsdisplay", "hitboxoutline",
            "potiontimer", "mousedelayfix", "smoothswings", "soundtracker",
            "nametagenhancer", "knockbacktuner"
        };
        
        return Arrays.asList(pvpModIds).contains(modId.toLowerCase());
    }
    
    private PvPMod createPvPMod(ModContainer container) {
        String id = container.getMetadata().getId();
        String name = container.getMetadata().getName();
        String description = container.getMetadata().getDescription().orElse("No description available");
        String version = container.getMetadata().getVersion().getFriendlyString();
        PvPModCategory category = determineCategory(id);
        
        return new PvPMod(id, name, description, version, category, true);
    }
    
    private PvPModCategory determineCategory(String modId) {
        if (modId.contains("sodium") || modId.contains("lithium") || modId.contains("phosphor")) {
            return PvPModCategory.PERFORMANCE;
        } else if (modId.contains("iris") || modId.contains("optifine")) {
            return PvPModCategory.VISUAL;
        } else if (modId.contains("keystrokes") || modId.contains("hud") || modId.contains("display")) {
            return PvPModCategory.HUD;
        } else if (modId.contains("replay") || modId.contains("recording")) {
            return PvPModCategory.UTILITY;
        } else if (modId.contains("cape") || modId.contains("cosmetic")) {
            return PvPModCategory.COSMETIC;
        } else if (modId.contains("auto") || modId.contains("tip") || modId.contains("gg")) {
            return PvPModCategory.UTILITY;
        } else {
            return PvPModCategory.OTHER;
        }
    }
    
    public boolean toggleMod(String modId) {
        // Check if mod management is enabled before proceeding
        if (!isModManagementEnabled()) {
            LOGGER.warn("Mod management is disabled, cannot toggle mod: {}", modId);
            return false;
        }
        
        PvPMod mod = installedMods.get(modId);
        if (mod != null) {
            mod.setEnabled(!mod.isEnabled());
            LOGGER.info("Toggled mod {} to {}", modId, mod.isEnabled());
            return true;
        }
        return false;
    }
    
    /**
     * Check if mod management is enabled
     */
    private boolean isModManagementEnabled() {
        try {
            // Get the toggle manager from the main client class
            com.pvpcore.client.PvPCorePlusClient.getToggleManager();
            return com.pvpcore.client.PvPCorePlusClient.getToggleManager().isModManagementEnabled();
        } catch (Exception e) {
            // If toggle manager is not available, default to enabled
            LOGGER.warn("Toggle manager not available, defaulting to enabled: {}", e.getMessage());
            return true;
        }
    }
    
    public void addToFavorites(String modId) {
        PvPMod mod = installedMods.get(modId);
        if (mod != null && !favoriteMods.contains(mod)) {
            favoriteMods.add(mod);
            LOGGER.info("Added {} to favorites", modId);
        }
    }
    
    public void removeFromFavorites(String modId) {
        favoriteMods.removeIf(mod -> mod.getId().equals(modId));
        LOGGER.info("Removed {} from favorites", modId);
    }
    
    public List<PvPMod> getInstalledMods() {
        return new ArrayList<>(installedMods.values());
    }
    
    public List<PvPMod> getAvailableMods() {
        return new ArrayList<>(availableMods.values());
    }
    
    public List<PvPMod> getFavoriteMods() {
        return new ArrayList<>(favoriteMods);
    }
    
    public List<PvPMod> getModsByCategory(PvPModCategory category) {
        return installedMods.values().stream()
            .filter(mod -> mod.getCategory() == category)
            .toList();
    }
    
    public PvPMod getMod(String modId) {
        return installedMods.get(modId);
    }
}
