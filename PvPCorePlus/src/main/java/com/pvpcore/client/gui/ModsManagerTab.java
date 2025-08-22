package com.pvpcore.client.gui;

import com.pvpcore.client.manager.ModManager;
import com.pvpcore.client.mod.PvPMod;
import com.pvpcore.client.mod.PvPModCategory;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tab.Tab;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.stream.Collectors;

public class ModsManagerTab implements Tab {
    private final Screen parent;
    private final ModManager modManager;
    private final Text title;
    
    private TextFieldWidget searchBox;
    private List<PvPMod> filteredMods;
    private PvPModCategory selectedCategory;
    
    public ModsManagerTab(Screen parent, ModManager modManager) {
        this.parent = parent;
        this.modManager = modManager;
        this.title = Text.literal("Mods Manager");
        this.selectedCategory = null;
        updateFilteredMods();
    }
    
    @Override
    public Text getTitle() {
        return title;
    }
    
    @Override
    public void init() {
        // Search box
        searchBox = new TextFieldWidget(parent.textRenderer, 10, 30, 200, 20, Text.literal("Search mods..."));
        searchBox.setChangedListener(this::onSearchChanged);
        
        // Category filter buttons
        int x = 220;
        for (PvPModCategory category : PvPModCategory.values()) {
            ButtonWidget categoryButton = ButtonWidget.builder(
                Text.literal(category.getIcon() + " " + category.getDisplayName()),
                button -> {
                    selectedCategory = selectedCategory == category ? null : category;
                    updateFilteredMods();
                }
            ).dimensions(x, 30, 120, 20).build();
            
            // Highlight selected category
            if (selectedCategory == category) {
                categoryButton.setMessage(Text.literal("§a" + category.getIcon() + " " + category.getDisplayName()));
            }
            
            x += 125;
        }
        
        updateFilteredMods();
    }
    
    private void onSearchChanged(String searchText) {
        updateFilteredMods();
    }
    
    private void updateFilteredMods() {
        List<PvPMod> allMods = modManager.getInstalledMods();
        
        filteredMods = allMods.stream()
            .filter(mod -> {
                // Category filter
                if (selectedCategory != null && mod.getCategory() != selectedCategory) {
                    return false;
                }
                
                // Search filter
                String search = searchBox != null ? searchBox.getText().toLowerCase() : "";
                if (!search.isEmpty()) {
                    return mod.getName().toLowerCase().contains(search) ||
                           mod.getDescription().toLowerCase().contains(search) ||
                           mod.getId().toLowerCase().contains(search);
                }
                
                return true;
            })
            .collect(Collectors.toList());
    }
    
    @Override
    public void render(net.minecraft.client.util.math.MatrixStack matrices, int mouseX, int mouseY, float delta) {
        // Render search box
        if (searchBox != null) {
            searchBox.render(matrices, mouseX, mouseY, delta);
        }
        
        // Render mod list
        int y = 60;
        for (PvPMod mod : filteredMods) {
            renderModEntry(matrices, mod, 10, y, mouseX, mouseY);
            y += 25;
        }
        
        // Render stats
        String statsText = String.format("Showing %d of %d mods", 
            filteredMods.size(), modManager.getInstalledMods().size());
        parent.textRenderer.draw(matrices, statsText, 10, parent.height - 50, 0x888888);
    }
    
    private void renderModEntry(net.minecraft.client.util.math.MatrixStack matrices, PvPMod mod, int x, int y, int mouseX, int mouseY) {
        // Mod name and status
        String statusColor = mod.isEnabled() ? "§a" : "§c";
        String statusText = mod.isEnabled() ? "●" : "○";
        String modText = statusColor + statusText + " " + mod.getName() + " v" + mod.getVersion();
        
        parent.textRenderer.draw(matrices, modText, x, y, 0xFFFFFF);
        
        // Category and description
        String categoryText = mod.getCategory().getIcon() + " " + mod.getCategory().getDisplayName();
        parent.textRenderer.draw(matrices, categoryText, x + 250, y, 0x888888);
        
        // Truncated description
        String description = mod.getDescription();
        if (description.length() > 50) {
            description = description.substring(0, 47) + "...";
        }
        parent.textRenderer.draw(matrices, description, x + 400, y, 0xAAAAAA);
        
        // Favorite indicator
        if (mod.isFavorite()) {
            parent.textRenderer.draw(matrices, "★", x + 600, y, 0xFFD700);
        }
        
        // Experimental indicator
        if (mod.isExperimental()) {
            parent.textRenderer.draw(matrices, "🧪", x + 620, y, 0xFF6B6B);
        }
    }
    
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (searchBox != null && searchBox.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        
        // Check if clicked on mod entry
        int y = 60;
        for (PvPMod mod : filteredMods) {
            if (mouseY >= y && mouseY < y + 20 && mouseX >= 10 && mouseX < parent.width - 20) {
                handleModClick(mod, mouseX, mouseY);
                return true;
            }
            y += 25;
        }
        
        return false;
    }
    
    private void handleModClick(PvPMod mod, double mouseX, double mouseY) {
        // Toggle mod on/off
        if (mouseX >= 10 && mouseX < 30) {
            modManager.toggleMod(mod.getId());
        }
        // Toggle favorite
        else if (mouseX >= 600 && mouseX < 620) {
            if (mod.isFavorite()) {
                modManager.removeFromFavorites(mod.getId());
            } else {
                modManager.addToFavorites(mod.getId());
            }
        }
    }
    
    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (searchBox != null && searchBox.mouseReleased(mouseX, mouseY, button)) {
            return true;
        }
        return false;
    }
    
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (searchBox != null && searchBox.keyPressed(keyCode, scanCode, modifiers)) {
            return true;
        }
        return false;
    }
    
    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (searchBox != null && searchBox.charTyped(chr, modifiers)) {
            return true;
        }
        return false;
    }
}
