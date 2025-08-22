package com.pvpcore.client.gui;

import com.pvpcore.client.manager.ToggleManager;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableText;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Tab for managing toggle states of PvP Core+ features.
 * Allows users to enable/disable individual features and the entire system.
 */
public class ToggleManagerTab implements Tab {
    private final PvPControlCenterScreen parent;
    private final ToggleManager toggleManager;
    
    // UI Components
    private TextFieldWidget searchBox;
    private List<ButtonWidget> toggleButtons;
    private ButtonWidget systemToggleButton;
    private ButtonWidget resetDefaultsButton;
    
    // Filtering
    private String searchFilter = "";
    private List<String> filteredFeatures;
    
    public ToggleManagerTab(PvPControlCenterScreen parent) {
        this.parent = parent;
        this.toggleManager = parent.getToggleManager();
        this.toggleButtons = new ArrayList<>();
        this.filteredFeatures = new ArrayList<>();
        
        initializeUI();
        updateFilteredFeatures();
    }
    
    private void initializeUI() {
        // System toggle button (top of the screen)
        systemToggleButton = ButtonWidget.builder(
            Text.of("System: " + (toggleManager.isSystemEnabled() ? "ENABLED" : "DISABLED")),
            button -> {
                toggleManager.toggleSystem();
                button.setMessage(Text.of("System: " + (toggleManager.isSystemEnabled() ? "ENABLED" : "DISABLED")));
                updateAllToggleButtons();
            }
        ).dimensions(10, 10, 200, 20).build();
        
        // Reset defaults button
        resetDefaultsButton = ButtonWidget.builder(
            Text.of("Reset to Defaults"),
            button -> {
                toggleManager.resetToDefaults();
                updateAllToggleButtons();
                updateFilteredFeatures();
            }
        ).dimensions(220, 10, 150, 20).build();
        
        // Search box
        searchBox = new TextFieldWidget(
            parent.textRenderer,
            10, 40, 200, 20,
            Text.of("Search features...")
        );
        searchBox.setChangedListener(this::onSearchChanged);
        
        // Initialize toggle buttons for all features
        updateToggleButtons();
    }
    
    private void updateToggleButtons() {
        toggleButtons.clear();
        
        int buttonY = 70;
        int buttonWidth = 300;
        int buttonHeight = 20;
        int buttonSpacing = 25;
        
        for (String featureName : toggleManager.getAvailableFeatures()) {
            ButtonWidget button = ButtonWidget.builder(
                Text.of(getFeatureDisplayName(featureName) + ": " + 
                       (toggleManager.isFeatureEnabled(featureName) ? "ON" : "OFF")),
                btn -> {
                    toggleManager.toggleFeature(featureName);
                    btn.setMessage(Text.of(getFeatureDisplayName(featureName) + ": " + 
                                         (toggleManager.isFeatureEnabled(featureName) ? "ON" : "OFF")));
                }
            ).dimensions(10, buttonY, buttonWidth, buttonHeight).build();
            
            toggleButtons.add(button);
            buttonY += buttonSpacing;
        }
    }
    
    private void updateAllToggleButtons() {
        for (ButtonWidget button : toggleButtons) {
            String buttonText = button.getMessage().getString();
            String featureName = extractFeatureName(buttonText);
            if (featureName != null) {
                button.setMessage(Text.of(getFeatureDisplayName(featureName) + ": " + 
                                       (toggleManager.isFeatureEnabled(featureName) ? "ON" : "OFF")));
            }
        }
        
        // Update system toggle button
        systemToggleButton.setMessage(Text.of("System: " + (toggleManager.isSystemEnabled() ? "ENABLED" : "DISABLED")));
    }
    
    private String extractFeatureName(String buttonText) {
        // Extract feature name from button text like "Performance Monitoring: ON"
        if (buttonText.contains(": ")) {
            return buttonText.split(": ")[0];
        }
        return null;
    }
    
    private String getFeatureDisplayName(String featureName) {
        // Convert feature names to display names
        switch (featureName) {
            case "performance_monitoring": return "Performance Monitoring";
            case "mod_management": return "Mod Management";
            case "config_editing": return "Configuration Editing";
            case "gui_rendering": return "GUI Rendering";
            case "experimental_features": return "Experimental Features";
            case "event_processing": return "Event Processing";
            case "auto_save": return "Auto Save";
            case "modpack_sync": return "Modpack Sync";
            case "keystrokes_display": return "Keystrokes Display";
            case "performance_overlay": return "Performance Overlay";
            case "mod_status_display": return "Mod Status Display";
            case "fps_counter": return "FPS Counter";
            case "ping_display": return "Ping Display";
            default: return featureName.replace("_", " ").toUpperCase();
        }
    }
    
    private void onSearchChanged(String searchText) {
        this.searchFilter = searchText.toLowerCase();
        updateFilteredFeatures();
    }
    
    private void updateFilteredFeatures() {
        filteredFeatures.clear();
        
        for (String featureName : toggleManager.getAvailableFeatures()) {
            if (searchFilter.isEmpty() || 
                getFeatureDisplayName(featureName).toLowerCase().contains(searchFilter) ||
                featureName.toLowerCase().contains(searchFilter)) {
                filteredFeatures.add(featureName);
            }
        }
        
        // Update toggle buttons to show only filtered features
        updateToggleButtons();
    }
    
    @Override
    public void render(net.minecraft.client.util.math.MatrixStack matrices, int mouseX, int mouseY, float delta) {
        // Render search box
        searchBox.render(matrices, mouseX, mouseY, delta);
        
        // Render system toggle button
        systemToggleButton.render(matrices, mouseX, mouseY, delta);
        
        // Render reset defaults button
        resetDefaultsButton.render(matrices, mouseX, mouseY, delta);
        
        // Render toggle buttons for filtered features
        for (ButtonWidget button : toggleButtons) {
            button.render(matrices, mouseX, mouseY, delta);
        }
        
        // Render status summary
        String statusText = String.format("Showing %d of %d features", 
            filteredFeatures.size(), toggleManager.getAvailableFeatures().size());
        parent.textRenderer.draw(matrices, statusText, 10, parent.height - 50, 0x888888);
        
        // Render system status
        String systemStatus = "System Status: " + (toggleManager.isSystemEnabled() ? "ENABLED" : "DISABLED");
        int statusColor = toggleManager.isSystemEnabled() ? 0x00FF00 : 0xFF0000;
        parent.textRenderer.draw(matrices, systemStatus, 10, parent.height - 30, statusColor);
    }
    
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // Check search box
        if (searchBox.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        
        // Check system toggle button
        if (systemToggleButton.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        
        // Check reset defaults button
        if (resetDefaultsButton.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        
        // Check feature toggle buttons
        for (ButtonWidget toggleButton : toggleButtons) {
            if (toggleButton.mouseClicked(mouseX, mouseY, button)) {
                return true;
            }
        }
        
        return false;
    }
    
    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        // Check search box
        if (searchBox.mouseReleased(mouseX, mouseY, button)) {
            return true;
        }
        
        // Check system toggle button
        if (systemToggleButton.mouseReleased(mouseX, mouseY, button)) {
            return true;
        }
        
        // Check reset defaults button
        if (resetDefaultsButton.mouseReleased(mouseX, mouseY, button)) {
            return true;
        }
        
        // Check feature toggle buttons
        for (ButtonWidget toggleButton : toggleButtons) {
            if (toggleButton.mouseReleased(mouseX, mouseY, button)) {
                return true;
            }
        }
        
        return false;
    }
    
    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        return false;
    }
    
    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        return false;
    }
    
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return searchBox.keyPressed(keyCode, scanCode, modifiers);
    }
    
    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        return searchBox.keyReleased(keyCode, scanCode, modifiers);
    }
    
    @Override
    public boolean charTyped(char chr, int modifiers) {
        return searchBox.charTyped(chr, modifiers);
    }
    
    @Override
    public void resize(int width, int height) {
        // Update button positions if needed
        updateToggleButtons();
    }
}
