# ⚔️ PvP Core+ - The Ultimate Modular PvP Client for Fabric

[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.5-green.svg)](https://minecraft.net)
[![Fabric](https://img.shields.io/badge/Fabric-Loader-blue.svg)](https://fabricmc.net)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

## 🎯 Overview

PvP Core+ is a revolutionary client-side mod that acts as a central hub for all PvP-related mods, allowing players to enable, disable, configure, and test them with ease. This mod improves performance, usability, and customization in competitive PvP settings.

## 🔑 Core Features

### 🔁 R-SHIFT Menu Interface (PvP Control Center)
- Press **R-SHIFT** to open a drag-and-drop GUI
- Clean, resizable, themeable UI with search, categories, and favorites
- Four main tabs: Mods Manager, Config Editor, Performance Stats, Testing Arena

### 🔌 Integrated PvP Mod Loader
- Scans installed Fabric mods tagged as "PvP"
- Real-time enable/disable without restarting the game
- Auto-suggests popular PvP mods if not installed

### 🛠️ On-the-Fly Configuration
- Open any mod's config directly from the GUI
- Live apply changes (no relaunch required)
- Compatible with Cloth Config, Auto Config, and custom APIs

### 🧱 Bundled PvP Mods (Plug-n-Play Ready)

#### 🧍‍♂️ Big Names (pre-configured, toggleable)
- **Sodium + Iris** - Performance optimization + shaders
- **ReplayMod** - Fight review and analysis
- **Essential** - Friends + cosmetics
- **Fabric Capes** - Custom cape support
- **Saturation Display / ArmorStatusHUD** - Status information
- **Keystrokes Mod** - Key press display
- **Ping Display / FPS Display** - Network and performance info
- **Minimaps** - PvP legal minimap options
- **AutoGG, AutoTip, Autoreconnect** - Quality of life features

#### 🔬 Lesser-Known Mods (for advanced PvPers)
- **Reach Display Mod** - Reach measurement (not extension)
- **HitBox Outline Mod** - Visual hitbox display
- **PotionTimer+** - Enhanced potion timing
- **Mouse Delay Fix** - Input lag reduction
- **Smooth Swings / Animations** - Visual improvements
- **Sound Tracker** - Audio cue tracking
- **NameTag Enhancer** - Enhanced player identification
- **Ping-Based Knockback Tuner** - Visual feedback system

#### 🧠 Experimental Slot
- **Click pattern visualizer** - Analyze clicking patterns
- **CPS smoothing** - Smooth click rate display
- **Real-time latency interpolator** - Network optimization

### 📦 PvP Modpack Sync (Optional)
- Connects to popular PvP servers or modpack repositories
- Automatic download and enablement of correct mods based on server

## 🛡️ Safety & Compliance

- **100% Client-Side Only** - Safe for vanilla/PvP servers
- **No Cheats** - Does not modify gameplay unfairly
- **Cosmetic & Informative** - All features are visual or performance-related
- **Server Compliant** - Fully compliant with most server rules

## 🚀 Getting Started

### Prerequisites
- Minecraft 1.21.5
- Fabric Loader 0.15.0+
- Fabric API
- Java 17+

### Installation
1. Download the latest release from [Releases](../../releases)
2. Place the JAR file in your `mods` folder
3. Launch Minecraft with Fabric
4. Press **R-SHIFT** to open the PvP Control Center

### Building from Source
```bash
git clone https://github.com/pvpcore/pvp-core-plus.git
cd pvp-core-plus
./gradlew build
```

## 📁 Project Structure

```
src/main/java/com/pvpcore/client/
├── PvPCorePlusClient.java          # Main client class
├── gui/                            # GUI components
│   ├── PvPControlCenterScreen.java # Main control center
│   ├── ModsManagerTab.java         # Mods management tab
│   ├── ConfigEditorTab.java        # Configuration editor
│   ├── PerformanceStatsTab.java    # Performance monitoring
│   └── TestingArenaTab.java        # Experimental features
├── manager/                        # Core managers
│   ├── ModManager.java             # Mod detection and management
│   ├── PerformanceManager.java     # Performance monitoring
│   └── ConfigManager.java          # Configuration management
├── mod/                           # Mod-related classes
│   ├── PvPMod.java               # Individual mod representation
│   └── PvPModCategory.java       # Mod categorization
└── integration/                   # Third-party integrations
    └── ModMenuIntegration.java    # ModMenu compatibility
```

## 🎨 Customization

### Themes
- Default theme included
- Custom theme support (coming soon)
- Color scheme customization

### Key Bindings
- **R-SHIFT** - Open PvP Control Center (default)
- Customizable through Minecraft's key bindings menu

### Configuration
- JSON-based configuration file
- Automatic saving
- Import/export support (planned)

## 🔧 Development

### Building
```bash
./gradlew build
```

### Running in Development
```bash
./gradlew runClient
```

### Testing
```bash
./gradlew test
```

## 🤝 Contributing

We welcome contributions! Please see our [Contributing Guide](CONTRIBUTING.md) for details.

### Areas for Contribution
- New PvP mod integrations
- UI/UX improvements
- Performance optimizations
- Bug fixes and feature requests

## 📋 Roadmap

### v1.0.0 (Current)
- ✅ Basic mod management
- ✅ Performance monitoring
- ✅ Configuration system
- ✅ R-SHIFT menu interface

### v1.1.0 (Planned)
- 🔄 Advanced configuration editing
- 🔄 Modpack sync functionality
- 🔄 Performance graphs and analytics
- 🔄 Custom themes

### v1.2.0 (Future)
- 🔮 Experimental tools implementation
- 🔮 Advanced PvP analytics
- 🔮 Server-specific presets
- 🔮 Community mod repository

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- **Fabric Team** - For the amazing modding platform
- **Sodium Team** - For performance optimization inspiration
- **PvP Community** - For feedback and feature suggestions
- **All Contributors** - For making this project possible

## 📞 Support

- **Discord**: [Join our Discord](https://discord.gg/pvpcore)
- **Issues**: [GitHub Issues](../../issues)
- **Discussions**: [GitHub Discussions](../../discussions)
- **Wiki**: [Project Wiki](../../wiki)

## ⭐ Star History

[![Star History Chart](https://api.star-history.com/svg?repos=pvpcore/pvp-core-plus&type=Date)](https://star-history.com/#pvpcore/pvp-core-plus&Date)

---

**Made with ❤️ for the PvP community**

*PvP Core+ - Elevating your PvP experience to the next level*
