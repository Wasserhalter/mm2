package com.pvpcore.client.mod;

public class PvPMod {
    private final String id;
    private final String name;
    private final String description;
    private final String version;
    private final PvPModCategory category;
    private boolean enabled;
    private boolean favorite;
    private boolean experimental;
    
    public PvPMod(String id, String name, String description, String version, PvPModCategory category, boolean enabled) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.version = version;
        this.category = category;
        this.enabled = enabled;
        this.favorite = false;
        this.experimental = false;
    }
    
    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getVersion() { return version; }
    public PvPModCategory getCategory() { return category; }
    public boolean isEnabled() { return enabled; }
    public boolean isFavorite() { return favorite; }
    public boolean isExperimental() { return experimental; }
    
    // Setters
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public void setFavorite(boolean favorite) { this.favorite = favorite; }
    public void setExperimental(boolean experimental) { this.experimental = experimental; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PvPMod that = (PvPMod) obj;
        return id.equals(that.id);
    }
    
    @Override
    public int hashCode() {
        return id.hashCode();
    }
    
    @Override
    public String toString() {
        return String.format("PvPMod{id='%s', name='%s', enabled=%s, category=%s}", 
            id, name, enabled, category);
    }
}
