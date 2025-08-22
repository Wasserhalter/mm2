# PvP Core+ Project Structure

## 📁 Complete Project Overview

```
PvPCorePlus/
├── 📄 README.md                    # Comprehensive project documentation
├── 📄 LICENSE                      # MIT License
├── 📄 PROJECT_STRUCTURE.md         # This file
├── ⚙️ build.gradle                 # Main build configuration
├── ⚙️ gradle.properties            # Gradle and mod properties
├── ⚙️ settings.gradle              # Gradle settings
├── ⚙️ gradlew.bat                  # Windows Gradle wrapper
└── 📁 src/
    └── 📁 main/
        ├── 📁 java/
        │   └── 📁 com/
        │       └── 📁 pvpcore/
        │           └── 📁 client/
        │               ├── 🚀 PvPCorePlusClient.java      # Main client entry point
        │               ├── 📁 gui/                        # User interface components
        │               │   ├── 🖥️ PvPControlCenterScreen.java  # Main control center
        │               │   ├── 📋 ModsManagerTab.java     # Mods management tab
        │               │   ├── ⚙️ ConfigEditorTab.java    # Configuration editor
        │               │   ├── 📊 PerformanceStatsTab.java # Performance monitoring
        │               │   └── 🧪 TestingArenaTab.java    # Experimental features
        │               ├── 📁 manager/                    # Core system managers
        │               │   ├── 🔌 ModManager.java         # Mod detection & management
        │               │   ├── 📈 PerformanceManager.java # Performance monitoring
        │               │   └── ⚙️ ConfigManager.java      # Configuration management
        │               ├── 📁 mod/                        # Mod-related classes
        │               │   ├── 📦 PvPMod.java            # Individual mod representation
        │               │   └── 🏷️ PvPModCategory.java    # Mod categorization
        │               └── 📁 integration/                # Third-party integrations
        │                   └── 🔗 ModMenuIntegration.java # ModMenu compatibility
        └── 📁 resources/
            ├── 📄 fabric.mod.json                         # Mod metadata
            ├── 📄 pvp-core-plus.mixins.json               # Mixin configuration
            └── 📁 assets/
                └── 📁 pvpcore/
                    └── 📁 lang/
                        └── 📄 en_us.json                  # English localization
```

