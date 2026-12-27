<div align="center">
  <img src="docs/assets/clownclient-readme-banner.svg" alt="ClownClient — Minecraft Java on Android" width="100%">
  <br>
  <strong>A Minecraft: Java Edition launcher made for Android.</strong>
  <br><br>
  <a href="#features">Features</a> ·
  <a href="#getting-started">Getting started</a> ·
  <a href="#building-from-source">Build from source</a> ·
  <a href="#credits--licence">Credits & licence</a>
  <br><br>
  <a href="https://clownclient.dpdns.org/">Website</a> ·
  <a href="https://discord.gg/w7TVxxHhfX">Discord</a> ·
  <a href="https://github.com/revengopb/ClownClient-v1/releases/latest">Latest release</a>
</div>

---

**ClownClient V1** brings Minecraft: Java Edition to Android with a touch-friendly launcher, configurable game profiles and mobile-focused controls.

> **Platform:** Android · **Application ID:** `pro.clownclient.x` · **Release channel:** V1

## Features

- **Minecraft Java on Android** — create and manage separate game instances and choose the Minecraft version and loader that fits your setup.
- **Mod-loader support** — launcher workflows cover common options such as Fabric, Forge and NeoForge; availability depends on the selected Minecraft version.
- **Mods and resource packs** — manage game content and configure your Minecraft setup.
- **Touch controls** — use the on-screen controls, virtual keyboard and mouse, or connect supported external input devices.
- **Performance settings** — adjust memory and graphics-related options to suit your device.
- **Skins and customization** — personalize supported launcher and in-game appearance features.
- **Discord presence** — optional Rich Presence integration where supported.

Compatibility and performance depend on the Android device, Minecraft version, Java runtime, renderer and installed mods. Not every loader or mod works with every game version.

## Getting started

1. Open the [latest ClownClient release](https://github.com/revengopb/ClownClient-v1/releases/latest).
2. Download the APK asset from the release.
3. Install ClownClient on your Android device. Android may ask you to allow installation from your browser or file manager.
4. Open ClownClient, configure your account and create a game instance.
5. Select a Minecraft version and supported loader, install the required game files, then launch.

**Updates:** ClownClient can check for published releases and download an update. Android still requires the user to approve installation of an updated APK; a regular app cannot silently replace itself.

Back up important worlds before changing launchers, game versions or mod configurations. Minecraft account ownership and server authentication requirements are separate from ClownClient.

## Building from source

The Android project is built with [GitHub Actions](.github/workflows/android.yml). Open the repository's **Actions** tab to view build progress and downloadable artifacts.

A clean checkout may need the project's configured Android SDK, NDK and build payloads. Release builds also require the repository's private signing configuration. Keep signing keys and passwords private; never commit them to the repository.

## Project layout

| Directory | Purpose |
| --- | --- |
| `app/` | Android application, launcher interface and platform integration |
| `core/` | Launcher core and game-instance logic |
| `hostagent/` | World-hosting support components |
| `relay-server/` | Relay server source |
| `tools/` | Build and project utilities |
| `docs/` | Project documentation and README artwork |

## Notes

- Minecraft versions, mod loaders, renderers and individual mods have different compatibility requirements.
- Some features require an internet connection or additional downloads.
- Successful CI builds do not replace testing on a real Android device.
- ClownClient is an independent community project and is not an official Minecraft product.

## Credits & licence

ClownClient is based on open-source launcher components, including work from the PojavLauncher and Amethyst communities. Their respective licences and attribution requirements continue to apply. See the repository's [licence](LICENSE), notices and third-party dependency documentation for details.

Minecraft is a trademark of Mojang Studios. ClownClient is not affiliated with or endorsed by Mojang or Microsoft.

---

<div align="center">
  <strong>ClownClient</strong><br>
  <sub>MINECRAFT JAVA • ANDROID</sub>
</div>
