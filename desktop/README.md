# ClownClient for Windows

This is the Windows desktop application module. It is intentionally separate from the Android application so Windows work does not change the APK's Android packaging, application ID, signing, or native libraries.

## Build

On Windows 10/11 with JDK 17 and WiX Toolset 3 installed:

```powershell
.gradlew.bat :desktop:run
.gradlew.bat :desktop:packageExe
```

The installer is produced under `desktop/build/compose/binaries/main/exe/`.

## Current status

This is the desktop UI/build foundation only. It links the shared `:core` module, but the desktop UI does not yet integrate all Android screens or platform services and does not launch Minecraft yet. Windows-specific Java runtime provisioning, native LWJGL/renderers, authentication, input/window handling, and feature parity remain implementation work. Do not describe this preview as feature-complete.
