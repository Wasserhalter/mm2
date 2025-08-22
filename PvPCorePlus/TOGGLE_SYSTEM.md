# 🔘 PvP Core+ Toggle System Documentation

## 📋 Overview

The PvP Core+ Toggle System provides a centralized way to control which features are enabled or disabled throughout the entire mod. This system ensures that:

- **Performance**: Disabled features don't consume resources
- **User Control**: Users can enable/disable features based on their preferences
- **Safety**: Critical features can be disabled if needed
- **Flexibility**: Features can be toggled on-the-fly without restarting

## 🏗️ Architecture

### Core Components

1. **ToggleManager** - Central controller for all toggle states
2. **Feature Toggles** - Individual feature enable/disable switches
3. **System Toggle** - Master switch for the entire system
4. **GUI Integration** - User interface for controlling toggles

### Toggle Hierarchy

```
System Toggle (Master Switch)
├── Performance Monitoring
├── Mod Management
├── Configuration Editing
├── GUI Rendering
├── Experimental Features
├── Event Processing
├── Auto Save
├── Modpack Sync
├── PvP-Specific Features
│   ├── Keystrokes Display
│   ├── Performance Overlay
│   ├── Mod Status Display
│   ├── FPS Counter
│   └── Ping Display
```

## 🚀 Usage Examples

### Basic Feature Execution

```java
// Check if a feature is enabled before executing
if (toggleManager.isFeatureEnabled("performance_monitoring")) {
    // Execute performance monitoring code
    updatePerformanceMetrics();
}
```

### Using the Helper Method

```java
// Use the provided helper method for cleaner code
executeFeatureIfEnabled("mod_management", () -> {
    // This code only runs if mod management is enabled
    scanInstalledMods();
    updateModList();
});
```

### Complex Feature Dependencies

```java
// Check multiple feature dependencies
if (toggleManager.isSystemEnabled() &&
    toggleManager.isFeatureEnabled("performance_monitoring") &&
    toggleManager.isFeatureEnabled("mod_management")) {
    
    // Execute complex feature that requires multiple components
    runAdvancedAnalytics();
}
```

### Conditional Behavior

```java
// Different behavior based on toggle state
if (toggleManager.isFeatureEnabled("experimental_features")) {
    // Show advanced options
    renderAdvancedUI();
} else {
    // Show basic options
    renderBasicUI();
}
```

## 🔧 Implementation Patterns

### 1. Direct Toggle Checking

```java
public void someFeature() {
    if (!toggleManager.isFeatureEnabled("feature_name")) {
        return; // Early return if disabled
    }
    
    // Feature code here
    executeFeatureLogic();
}
```

### 2. Wrapper Method Pattern

```java
public void executeFeatureIfEnabled(String featureName, Runnable featureCode) {
    if (toggleManager.isFeatureEnabled(featureName)) {
        featureCode.run();
    }
}

// Usage
executeFeatureIfEnabled("performance_monitoring", () -> {
    updateFPS();
    updateMemoryUsage();
    updatePing();
});
```

### 3. Exception-Safe Pattern

```java
public void safeFeature() {
    try {
        if (!toggleManager.isFeatureEnabled("feature_name")) {
            return;
        }
        
        // Feature code here
        
    } catch (Exception e) {
        // If toggle manager is not available, default to enabled
        LOGGER.warn("Toggle manager not available, executing feature by default");
        executeFeatureLogic();
    }
}
```

## 📱 GUI Integration

### Toggle Manager Tab

The Toggle Manager Tab provides a user-friendly interface for controlling all toggle states:

- **System Toggle**: Master switch for the entire system
- **Feature Toggles**: Individual switches for each feature
- **Search Functionality**: Find specific features quickly
- **Reset to Defaults**: Restore default toggle states
- **Real-time Updates**: See changes immediately

### Accessing Toggle States

```java
// From any GUI component
ToggleManager toggleManager = PvPCorePlusClient.getToggleManager();

// Check system status
if (toggleManager.isSystemEnabled()) {
    // Render GUI elements
    renderFeatureButtons();
}

// Check specific features
if (toggleManager.isFeatureEnabled("performance_overlay")) {
    renderPerformanceOverlay();
}
```

## 🛡️ Safety Features

### Graceful Degradation

- If the ToggleManager is not available, features default to enabled
- Logs warnings when toggle checks fail
- No crashes or errors from missing toggle states

### Default Values

- System starts with sensible defaults
- Performance-critical features enabled by default
- Experimental features disabled by default
- User preferences are preserved

### Error Handling

```java
private boolean isFeatureEnabled(String featureName) {
    try {
        ToggleManager toggleManager = PvPCorePlusClient.getToggleManager();
        return toggleManager.isFeatureEnabled(featureName);
    } catch (Exception e) {
        // Default to enabled if toggle manager unavailable
        LOGGER.warn("Toggle manager not available, defaulting to enabled: {}", e.getMessage());
        return true;
    }
}
```

## 📊 Performance Impact

### Minimal Overhead

- Toggle checks are simple boolean operations
- No complex calculations or database queries
- Cached toggle states for fast access
- Asynchronous updates when possible

### Resource Savings

- Disabled features don't execute code
- No unnecessary GUI rendering
- Reduced memory usage for disabled components
- Lower CPU usage when features are off

## 🔄 State Persistence

### Configuration Storage

Toggle states are automatically saved to the configuration file:

```json
{
  "toggles": {
    "system_enabled": true,
    "performance_monitoring": true,
    "mod_management": true,
    "experimental_features": false
  }
}
```

### Auto-Save

- Changes are saved immediately
- No manual save required
- Persistent across game sessions
- Backup configuration support

## 🧪 Testing and Debugging

### Toggle Status Logging

```java
// Enable debug logging to see toggle checks
LOGGER.debug("Feature '{}' toggle check: {}", featureName, isEnabled);

// Log toggle state changes
LOGGER.info("Feature '{}' toggled to: {}", featureName, newState);
```

### Status Monitoring

```java
// Get current toggle status summary
String status = toggleManager.getToggleStatusSummary();
LOGGER.info("Current toggle status:\n{}", status);
```

### Testing Disabled Features

```java
// Temporarily disable a feature for testing
toggleManager.setFeatureEnabled("performance_monitoring", false);

// Test that the feature doesn't execute
// ... test code ...

// Re-enable the feature
toggleManager.setFeatureEnabled("performance_monitoring", true);
```

## 📋 Best Practices

### 1. Always Check Toggles

```java
// ❌ Bad - No toggle check
public void badFeature() {
    expensiveOperation();
}

// ✅ Good - Toggle check included
public void goodFeature() {
    if (!toggleManager.isFeatureEnabled("feature_name")) {
        return;
    }
    expensiveOperation();
}
```

### 2. Use Descriptive Feature Names

```java
// ❌ Bad - Unclear feature name
toggleManager.isFeatureEnabled("feature1")

// ✅ Good - Clear, descriptive name
toggleManager.isFeatureEnabled("performance_monitoring")
```

### 3. Handle Missing Toggle Manager

```java
// Always provide fallback behavior
try {
    if (toggleManager.isFeatureEnabled("feature_name")) {
        executeFeature();
    }
} catch (Exception e) {
    // Default behavior when toggle manager unavailable
    executeFeatureByDefault();
}
```

### 4. Group Related Features

```java
// Check related features together
if (toggleManager.isFeatureEnabled("performance_monitoring") &&
    toggleManager.isFeatureEnabled("performance_overlay")) {
    
    // Both performance features are enabled
    showDetailedPerformanceInfo();
}
```

## 🚨 Common Pitfalls

### 1. Forgetting Toggle Checks

```java
// This will always execute regardless of toggle state
public void alwaysExecutes() {
    expensiveOperation(); // ❌ No toggle check
}
```

### 2. Complex Toggle Logic

```java
// ❌ Bad - Complex, hard to understand
if ((toggleManager.isFeatureEnabled("a") && toggleManager.isFeatureEnabled("b")) ||
    (toggleManager.isFeatureEnabled("c") && !toggleManager.isFeatureEnabled("d"))) {
    // What does this do?
}

// ✅ Good - Clear, simple logic
boolean canExecute = toggleManager.isFeatureEnabled("required_feature");
if (canExecute) {
    executeFeature();
}
```

### 3. Not Handling Exceptions

```java
// ❌ Bad - Could crash if toggle manager unavailable
public void unsafeFeature() {
    if (toggleManager.isFeatureEnabled("feature_name")) { // Could throw exception
        executeFeature();
    }
}
```

## 🔮 Future Enhancements

### Planned Features

- **Toggle Profiles**: Save/load different toggle configurations
- **Conditional Toggles**: Enable features based on other conditions
- **Toggle Scheduling**: Automatically enable/disable features at certain times
- **Toggle Analytics**: Track which features are used most
- **Remote Toggle Control**: Server-side toggle management

### Extension Points

The toggle system is designed to be easily extensible:

```java
// Add new feature toggles
toggleManager.setFeatureEnabled("new_feature", true);

// Custom toggle logic
if (toggleManager.isFeatureEnabled("custom_feature") && 
    someOtherCondition()) {
    executeCustomFeature();
}
```

## 📚 API Reference

### ToggleManager Methods

| Method | Description |
|--------|-------------|
| `isSystemEnabled()` | Check if entire system is enabled |
| `isFeatureEnabled(String)` | Check if specific feature is enabled |
| `toggleSystem()` | Toggle system on/off |
| `toggleFeature(String)` | Toggle specific feature |
| `setFeatureEnabled(String, boolean)` | Set feature to specific state |
| `resetToDefaults()` | Reset all toggles to defaults |
| `getToggleStatusSummary()` | Get human-readable status summary |

### Feature Names

| Feature | Description | Default |
|---------|-------------|---------|
| `performance_monitoring` | Performance metrics collection | Enabled |
| `mod_management` | Mod enable/disable functionality | Enabled |
| `config_editing` | Configuration file editing | Enabled |
| `gui_rendering` | User interface rendering | Enabled |
| `experimental_features` | Experimental PvP tools | Disabled |
| `event_processing` | Game event handling | Enabled |
| `auto_save` | Automatic configuration saving | Enabled |
| `modpack_sync` | Modpack synchronization | Disabled |

## 🎯 Conclusion

The PvP Core+ Toggle System provides a robust, flexible, and user-friendly way to control feature execution throughout the mod. By following the patterns and best practices outlined in this documentation, developers can ensure that their features respect user preferences and system state while maintaining excellent performance and reliability.

Remember: **Always check toggle status before executing features!**
