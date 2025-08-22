package com.pvpcore.client.mod;

public enum PvPModCategory {
    PERFORMANCE("Performance", "⚡", "Performance optimization mods"),
    VISUAL("Visual", "🎨", "Visual enhancements and shaders"),
    HUD("HUD", "📱", "Heads-up display elements"),
    UTILITY("Utility", "🛠️", "General utility mods"),
    SOCIAL("Social", "👥", "Social features and cosmetics"),
    COSMETIC("Cosmetic", "✨", "Visual customization"),
    EXPERIMENTAL("Experimental", "🧪", "Experimental features"),
    OTHER("Other", "📦", "Miscellaneous mods");
    
    private final String displayName;
    private final String icon;
    private final String description;
    
    PvPModCategory(String displayName, String icon, String description) {
        this.displayName = displayName;
        this.icon = icon;
        this.description = description;
    }
    
    public String getDisplayName() { return displayName; }
    public String getIcon() { return icon; }
    public String getDescription() { return description; }
    
    @Override
    public String toString() {
        return displayName;
    }
}
