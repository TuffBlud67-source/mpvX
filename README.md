<div align="center">

<img src="app/src/main/ic_launcher-playstore.png" width="112" height="112" alt="mpvX logo" />

# mpvX

**Cinema-grade Android video playback, powered by `libmpv` and crafted with Jetpack Compose.**

<p>
  <a href="https://github.com/TuffBlud67-source/mpvX-player/releases/latest">
    <img src="https://img.shields.io/github/v/release/TuffBlud67-source/mpvX-player?style=for-the-badge&label=RELEASE&color=6366F1&labelColor=0F172A" alt="Latest Release" />
  </a>
  <a href="https://github.com/TuffBlud67-source/mpvX-player/actions/workflows/build.yml">
    <img src="https://img.shields.io/github/actions/workflow/status/TuffBlud67-source/mpvX-player/build.yml?style=for-the-badge&label=BUILD&color=10B981&labelColor=0F172A" alt="Build Status" />
  </a>
  <a href="LICENSE">
    <img src="https://img.shields.io/badge/LICENSE-APACHE%202.0-3B82F6?style=for-the-badge&labelColor=0F172A" alt="Apache 2.0 License" />
  </a>
</p>

<p>
  <img src="https://img.shields.io/badge/Android-8.0%2B%20(API%2026)-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android 8.0+" />
  <img src="https://img.shields.io/badge/Kotlin-2.3.10-7F52FF?style=flat-square&logo=kotlin&logoColor=white" alt="Kotlin 2.3.10" />
  <img src="https://img.shields.io/badge/Engine-libmpv-9333EA?style=flat-square" alt="libmpv" />
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose%20%26%20M3-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Package-xyz.mpv.X-0EA5E9?style=flat-square" alt="Package xyz.mpv.X" />
</p>

<p>
  <a href="#-showcase">Showcase</a>
  &nbsp;·&nbsp;
  <a href="#-features">Features</a>
  &nbsp;·&nbsp;
  <a href="#-download">Download</a>
  &nbsp;·&nbsp;
  <a href="#-tech-stack">Tech Stack</a>
  &nbsp;·&nbsp;
  <a href="#-build-from-source">Build</a>
  &nbsp;·&nbsp;
  <a href="#-license">License</a>
</p>

<br />

<img src="fastlane/metadata/android/en-US/images/featureGraphic.png" width="100%" alt="mpvX feature banner" />

</div>

---

## ✦ Why mpvX?

Most mobile players either sacrifice decoding power for a pretty interface, or bury great playback engines under clunky menus. **mpvX** pairs the precision of **`libmpv`** with a fluid **Material 3 / Jetpack Compose** UI—built for smooth playback, full subtitle fidelity, and effortless local & network browsing.

> **Sharp rendering. Zero clutter. Built for long viewing sessions.**

---

## ◈ Showcase

<div align="center">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/glassplayer.png" width="94%" alt="mpvX glass player controls" />
  <br />
  <sub><b>Glass-style player overlay</b> — clean, translucent playback controls tuned for focus.</sub>
</div>

<br />

<div align="center">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/player.png" width="46%" alt="mpvX playback view" />
  &nbsp;&nbsp;
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/pip.png" width="46%" alt="mpvX picture-in-picture" />
  <br />
  <sub><b>Full playback view</b> &nbsp;·&nbsp; <b>Picture-in-Picture</b></sub>
</div>

<br />

<div align="center">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/folderscreen.png" width="27%" alt="mpvX folder browser" />
  &nbsp;
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/videoscreen.png" width="27%" alt="mpvX video list" />
  &nbsp;
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/about.png" width="34%" alt="mpvX about screen" />
  <br />
  <sub><b>Folders</b> &nbsp;·&nbsp; <b>Video Library</b> &nbsp;·&nbsp; <b>About &amp; Device Info</b></sub>
</div>

<br />

<details>
<summary><strong>More screenshots (Playlist Grid, Chapters, Frame Navigation, Controls Sheet)</strong></summary>
<br />
<div align="center">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/playlistwindow-grid.png" width="46%" alt="mpvX playlist grid" />
  &nbsp;
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/chapters.png" width="46%" alt="mpvX chapters sheet" />
  <br />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/framenavigation.png" width="46%" alt="mpvX frame navigation" />
  &nbsp;
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/moresheet.png" width="46%" alt="mpvX more controls sheet" />
  <br />
  <sub><b>Playlist Grid</b> &nbsp;·&nbsp; <b>Chapters</b> &nbsp;·&nbsp; <b>Frame Navigation</b> &nbsp;·&nbsp; <b>More Options Sheet</b></sub>
</div>
</details>

---

## ⚡ Features

<table>
  <tr>
    <td width="50%" valign="top">
      <h3>🎬 Playback Engine</h3>
      <ul>
        <li>Powered by <b>libmpv</b> with hardware &amp; software decoding fallback</li>
        <li>Full <b>ASS/SSA</b> subtitle styling, positioning, seeking &amp; custom fonts</li>
        <li>Multi-track audio &amp; subtitle switching with delay fine-tuning</li>
        <li><b>Anime4K</b> &amp; <b>HDR-to-SDR</b> tone-mapping shader presets</li>
        <li>A-B looping, frame-by-frame stepping &amp; chapter navigation</li>
        <li>Zoom &amp; pan, aspect ratio modes &amp; Picture-in-Picture (PiP)</li>
        <li>Background audio playback with MediaSession controls</li>
      </ul>
    </td>
    <td width="50%" valign="top">
      <h3>📁 Library &amp; Network</h3>
      <ul>
        <li>Fast local video indexing backed by <b>Room</b> &amp; metadata caching</li>
        <li>Clean folder &amp; video views with <b>grid / list</b> layout toggles</li>
        <li>Custom &amp; <b>M3U playlist</b> support with drag-to-reorder</li>
        <li>Native network streaming via <b>SMB, WebDAV &amp; FTP</b></li>
        <li>Multi-select, range selection &amp; breadcrumb navigation</li>
        <li>Watched, skipped, new &amp; flagged playback states</li>
        <li>Embedded cover-art &amp; smart frame thumbnail extraction</li>
      </ul>
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <h3>🎛️ Gestures &amp; Controls</h3>
      <ul>
        <li>Customizable double-tap skip durations</li>
        <li>Smooth vertical swipe gestures for brightness &amp; volume</li>
        <li>Horizontal scrubbing with live seek feedback</li>
        <li>Hold-to-speed boost &amp; granular playback speed slider</li>
        <li>Sleep timer &amp; lock-screen control protection</li>
        <li>Customizable player action buttons &amp; slots</li>
      </ul>
    </td>
    <td width="50%" valign="top">
      <h3>🎨 Design &amp; Personalization</h3>
      <ul>
        <li><b>Material You</b> dynamic color support (Android 12+)</li>
        <li>Light, Dark, System &amp; pure black <b>AMOLED</b> themes</li>
        <li>Animated theme transitions &amp; optional bouncy sliders</li>
        <li>Customizable bottom navigation tabs</li>
        <li>Per-video remembered playback &amp; track preferences</li>
        <li>Smart orientation lock &amp; video clipping helper</li>
      </ul>
    </td>
  </tr>
</table>

<details>
<summary><strong>Supported Formats &amp; Protocols</strong></summary>

- **Containers & Codecs:** Handled natively by `libmpv` / FFmpeg (MKV, MP4, WebM, AVI, MOV, TS, M2TS, FLV, H.264, HEVC, AV1, VP9, Opus, AAC, FLAC, AC3/EAC3, DTS, and more).
- **Subtitles:** ASS, SSA, SRT, VTT, PGS, VobSub, embedded & external files, plus custom font loading and online subtitle search support.
- **Network Protocols:** SMB (`smbj`), WebDAV (`sardine-android`), FTP (`commons-net`), HTTP/HTTPS streams (`okhttp` + local `nanohttpd` streaming proxy).

</details>

---

## ⬇️ Download

<div align="center">

<a href="https://github.com/TuffBlud67-source/mpvX-player/releases/latest">
  <img src="https://img.shields.io/badge/DOWNLOAD-LATEST%20APK-6366F1?style=for-the-badge&logo=github&logoColor=white" alt="Download latest mpvX APK" />
</a>
&nbsp;&nbsp;
<a href="https://github.com/TuffBlud67-source/mpvX-player/releases">
  <img src="https://img.shields.io/badge/VIEW%20ALL-RELEASES-1E293B?style=for-the-badge&logo=github&logoColor=white" alt="All releases" />
</a>

</div>

<br />

| ABI | Best For |
|:---|:---|
| `arm64-v8a` | Modern 64-bit Android phones & tablets *(recommended)* |
| `armeabi-v7a` | Older 32-bit ARM devices |
| `x86_64` | 64-bit emulators, Chromebooks & x86 tablets |
| `x86` | 32-bit emulators |
| `universal` | Single APK containing all ABIs *(larger download)* |

---

## 🧩 Tech Stack

| Layer | Technology |
|:---|:---|
| **Language** | Kotlin `2.3.10` |
| **UI & Navigation** | Jetpack Compose (`2026.02.01`), Material 3, Navigation 3 (`1.0.1`) |
| **Playback Engine** | `libmpv` (`mpvRex-libmpv:v0.1.2`) |
| **Persistence** | Room `2.8.4` + KSP |
| **Dependency Injection** | Koin `4.1.1` |
| **Networking** | OkHttp `5.3.2`, SMBJ `0.14.0`, Commons Net `3.12.0`, Sardine Android `0.8`, NanoHTTPD `2.3.1` |
| **Build System** | Gradle Kotlin DSL, Android Gradle Plugin `9.0.1`, Target SDK `36`, Min SDK `26` |
| **Package ID** | `xyz.mpv.X` |

---

## 🛠️ Build from Source

### Prerequisites
- **JDK 17+**
- **Android SDK** (`compileSdk 36`, Build Tools matching AGP `9.0.1`)
- **Git**

### Steps

```bash
git clone https://github.com/TuffBlud67-source/mpvX-player.git
cd mpvX-player

# Build debug APK
./gradlew assembleDebug

# Build release APK (unsigned unless releaseKeyStore properties are provided)
./gradlew assembleRelease

# Run unit tests
./gradlew testDebugUnitTest
```

Generated APKs are placed under `app/build/outputs/apk/`.

> **Note:** Signing a release APK uses optional Gradle properties: `releaseKeyStore`, `releaseKeyStorePassword`, `releaseKeyAlias`, and `releaseKeyPassword`.

---

## 🤝 Contributing

Contributions, bug reports, and feature ideas are welcome! Please read **[CONTRIBUTING.md](CONTRIBUTING.md)** before opening a pull request.

---

<details>
<summary><strong>Attribution &amp; Licenses</strong></summary>

mpvX acknowledges the open-source projects that have influenced, supported, or contributed to its development:

- [mpvRex](https://github.com/sfsakhawat999/mpvRex) — Apache-2.0 — direct upstream project
- [mpvEx](https://github.com/marlboro-advance/mpvEx) — Apache-2.0 — upstream project
- [mpv-android](https://github.com/mpv-android/mpv-android) — MIT
- [mpvKt](https://github.com/abdallahmehiz/mpvKt) — Apache-2.0
- [Next Player](https://github.com/anilbeesetti/nextplayer) — GPL-3.0
- [Gramophone](https://github.com/FoedusProgramme/Gramophone) — GPL-3.0

See **[Third-Party Licenses &amp; Attribution](THIRD_PARTY_LICENSES.md)** for complete source and license information.

</details>

## 📜 License

Original **mpvX** code is distributed under the **[Apache License 2.0](LICENSE)**, subject to the separate licenses and attribution requirements of third-party components.

**Third-party software is not relicensed as mpvX.** Copyright notices and applicable license terms remain with their respective authors and contributors.

<div align="center">
  <br />
  <sub>Crafted for smooth, distraction-free playback on Android.</sub>
</div>
