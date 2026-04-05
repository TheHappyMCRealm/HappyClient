# Happy Client 0.1 Beta

![Happy Client Logo](assets/logo.png) <!-- Placeholder for logo -->

A professional, lightweight Minecraft client built on the Fabric modding API. Focused on enhancing your gameplay experience through performance optimizations, extensive customization options, and cosmetic enhancements. Inspired by clients like LabyMod and Feather Client, but **completely cheat-free** and compliant with Minecraft's terms of service.

## ✨ Features

### 🚀 Performance Optimizations
- FPS boost settings and render optimizations
- Lazy loading for improved startup times
- Memory management enhancements

### 🎯 Customizable HUD
- Fully draggable and resizable HUD elements
- Elements include: FPS counter, CPS tracker, XYZ coordinates, ping display, direction indicator
- Real-time preview and editing

### 🎨 HUD Editor
- Enter editor mode by holding **LEFT SHIFT**
- Drag & drop positioning
- Outline visualization for elements
- Instant feedback and adjustments

### 🖥️ Modern ClickGUI
- Smooth animations and transitions
- Organized categories for settings
- Search functionality for quick access
- Support for 100+ customizable settings

### 👗 Cosmetics System
- Toggleable capes with custom designs
- Optional wings and particle effects
- Extensible system for future cosmetics
- Cosmetic manager GUI

### ⚙️ Advanced Settings System
- Boolean toggles, sliders, dropdown modes
- Keybind customization
- Persistent configuration saving
- Multiple config profiles support

### ⌨️ Keybind Manager
- Intuitive keybind assignment
- Conflict detection and resolution
- Per-module keybind settings

### 💾 Configuration
- Automatic config saving and loading
- Multiple profile support for different setups
- JSON-based config files

### 🎭 UI/UX
- Clean, modern font rendering
- Smooth animations throughout
- Professional design language

## 🏗️ Architecture

The client follows a modular, event-driven architecture for maintainability and extensibility:

```
src/main/java/com/thehappymcrealm/happyclient/
├── core/          # Core initialization and event handling
├── modules/       # Modular feature system
├── hud/           # HUD elements and editor
├── gui/           # ClickGUI and screens
├── cosmetics/     # Cosmetic rendering system
├── settings/      # Settings management
└── utils/         # Utility classes (rendering, config, etc.)
```

## 📋 Requirements

- **Minecraft**: 1.20.1
- **Fabric Loader**: 0.15.7 or higher
- **Fabric API**: 0.91.0 or higher
- **Java**: 17 or higher

## 🛠️ Building from Source

### Prerequisites
- Java 17+ JDK
- Gradle 7.4+ (or use included wrapper)

### Build Steps
1. Clone the repository:
   ```bash
   git clone https://github.com/TheHappyMCRealm/HappyClient.git
   cd HappyClient
   ```

2. Build the mod:
   ```bash
   ./gradlew build
   ```

3. The compiled JAR will be in `build/libs/`.

### Development Setup
1. Import the project into your IDE (IntelliJ IDEA recommended)
2. Run `./gradlew genSources` to generate source files
3. Use `./gradlew runClient` to launch Minecraft with the mod

## 📦 Installation

1. Download the latest release JAR from [Releases](https://github.com/TheHappyMCRealm/HappyClient/releases)
2. Ensure Fabric is installed for Minecraft 1.20.1
3. Place the JAR file in your `.minecraft/mods` folder
4. Launch Minecraft with Fabric

## 🎮 Usage

### Basic Usage
- Launch Minecraft with Fabric and the mod installed
- The client initializes automatically

### Accessing GUI
- Press **RSHIFT** (Right Shift) to open the ClickGUI
- Navigate through categories using mouse or keyboard
- Search for settings using the search bar

### HUD Editor
- Hold **LEFT SHIFT** while in-game to enter HUD editor mode
- Drag HUD elements to reposition them
- Resize elements by dragging corners (if supported)
- Release **LEFT SHIFT** to exit editor mode

### Cosmetics
- Access cosmetics through the ClickGUI under the "Cosmetics" category
- Toggle capes, wings, and other effects
- Customize appearance settings

### Settings
- All settings are accessible via the ClickGUI
- Changes are saved automatically
- Create multiple config profiles for different setups

## 🤝 Contributing

We welcome contributions! Please follow these guidelines:

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -am 'Add some feature'`
4. Push to the branch: `git push origin feature/your-feature`
5. Submit a pull request

### Development Guidelines
- Follow existing code style and architecture
- Add comments for complex logic
- Test changes thoroughly
- Update documentation as needed

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## ⚠️ Disclaimer

**Happy Client is designed for legitimate gameplay enhancement only.** This client does not contain any hacks, cheats, or unfair advantages. All features are cosmetic, performance-oriented, or quality-of-life improvements that comply with Minecraft's terms of service and EULA.

Use at your own risk. The developers are not responsible for any account bans or issues arising from mod usage.

## 🙏 Acknowledgments

- Fabric Team for the excellent modding API
- Minecraft community for inspiration and feedback
- All contributors and testers

## 📞 Support

- [GitHub Issues](https://github.com/TheHappyMCRealm/HappyClient/issues) for bug reports
- [Discussions](https://github.com/TheHappyMCRealm/HappyClient/discussions) for questions
- Discord: [Join our server](https://discord.gg/happyclient) (placeholder)

---

**Happy Client** - Enhancing Minecraft, one feature at a time. 🎉