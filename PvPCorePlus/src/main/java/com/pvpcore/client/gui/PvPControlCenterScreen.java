package com.pvpcore.client.gui;

import com.pvpcore.client.PvPCorePlusClient;
import com.pvpcore.client.manager.ModManager;
import com.pvpcore.client.manager.PerformanceManager;
import com.pvpcore.client.manager.ConfigManager;
import com.pvpcore.client.manager.ToggleManager;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TabNavigationWidget;
import net.minecraft.client.gui.tab.Tab;
import net.minecraft.client.gui.tab.TabManager;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;

public class PvPControlCenterScreen extends Screen {
    private static final Identifier TEXTURE = new Identifier("pvpcore", "textures/gui/control_center.png");
    
    private TabManager tabManager;
    private ModsManagerTab modsManagerTab;
    private ConfigEditorTab configEditorTab;
    private PerformanceStatsTab performanceStatsTab;
    private TestingArenaTab testingArenaTab;
    private ToggleManagerTab toggleManagerTab;
    
    private ModManager modManager;
    private PerformanceManager performanceManager;
    private ConfigManager configManager;
    private ToggleManager toggleManager;
    
    public PvPControlCenterScreen() {
        super(Text.literal("PvP Control Center"));
        
        this.modManager = PvPCorePlusClient.getModManager();
        this.performanceManager = PvPCorePlusClient.getPerformanceManager();
        this.configManager = PvPCorePlusClient.getConfigManager();
        this.toggleManager = PvPCorePlusClient.getToggleManager();
    }
    
    @Override
    protected void init() {
        super.init();
        
        // Initialize tabs
        modsManagerTab = new ModsManagerTab(this, modManager);
        configEditorTab = new ConfigEditorTab(this, configManager);
        performanceStatsTab = new PerformanceStatsTab(this, performanceManager);
        testingArenaTab = new TestingArenaTab(this);
        toggleManagerTab = new ToggleManagerTab(this);
        
        // Create tab manager
        tabManager = new TabManager(this, this.width, this.height - 40, 0, 20);
        tabManager.addTab(modsManagerTab);
        tabManager.addTab(configEditorTab);
        tabManager.addTab(performanceStatsTab);
        tabManager.addTab(testingArenaTab);
        tabManager.addTab(toggleManagerTab);
        
        // Add close button
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Close"), button -> {
            this.close();
        }).dimensions(this.width / 2 - 50, this.height - 30, 100, 20).build());
        
        // Set initial tab
        tabManager.selectTab(0);
    }
    
    public ToggleManager getToggleManager() {
        return toggleManager;
    }
    
    @Override
    public void render(net.minecraft.client.util.math.MatrixStack matrices, int mouseX, int mouseY, float delta) {
        this.renderBackground(matrices);
        
        // Render title
        drawCenteredText(matrices, this.textRenderer, this.title, this.width / 2, 10, 0xFFFFFF);
        
        // Render tabs
        tabManager.render(matrices, mouseX, mouseY, delta);
        
        super.render(matrices, mouseX, mouseY, delta);
    }
    
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (tabManager.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
    
    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (tabManager.mouseReleased(mouseX, mouseY, button)) {
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }
    
    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (tabManager.mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) {
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }
    
    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        if (tabManager.mouseScrolled(mouseX, mouseY, amount)) {
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, amount);
    }
    
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (tabManager.keyPressed(keyCode, scanCode, modifiers)) {
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
    
    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        if (tabManager.keyReleased(keyCode, scanCode, modifiers)) {
            return true;
        }
        return super.keyReleased(keyCode, scanCode, modifiers);
    }
    
    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (tabManager.charTyped(chr, modifiers)) {
            return true;
        }
        return super.charTyped(chr, modifiers);
    }
    
    @Override
    public void resize(net.minecraft.client.MinecraftClient client, int width, int height) {
        super.resize(client, width, height);
        tabManager.resize(width, height - 40);
    }
    
    @Override
    public boolean shouldPause() {
        return false;
    }
}
