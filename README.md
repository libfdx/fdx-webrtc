# fdx-webrtc

WebRTC data channels for [libFDX](https://github.com/libfdx/libfdx), a
[WebSocket signaling server](webrtc/signaling_server/) and a
[multiplayer arena](samples/multiplayer-webrtc/) for desktop, Android and web.

## Play locally

Use JDK 25 and run the Gradle wrapper from the repository root. On Windows,
use `.\gradlew.bat` in place of `./gradlew`. Android builds also need the
Android SDK. On Linux, the desktop runtime and native loopback test also
need ALSA, PulseAudio and X11 client libraries. See the [Ubuntu packages](.github/workflows/build.yml).

Start the signaling server in one terminal and leave it running.

```sh
./gradlew :webrtc:signaling_server:webrtc_signaling_server_run
```

In a second terminal, start the WebGL sample.

```sh
./gradlew :samples:multiplayer-webrtc:platform:web:libfdx_web_webgl_run
```

Open the URL printed by Gradle in two tabs. Select **Multiplayer** in both.
Select **Create Room** in the first tab, then **Refresh** and **Join** in
the second. Move with **WASD** or the arrow keys and shoot with the left
mouse button.

Desktop and web clients connect to `ws://127.0.0.1:7777`. The Android
emulator uses `ws://10.0.2.2:7777` to reach the host. A physical device
needs a reachable signaling server address. The sample also uses Google's
public STUN service when gathering ICE candidates.

## Other launchers

Run one task per client. Android tasks install and start the app on a
connected device or emulator. Direct3D 12 requires Windows.

```sh
./gradlew :samples:multiplayer-webrtc:platform:desktop:libfdx_desktop_jvm_gl_run
./gradlew :samples:multiplayer-webrtc:platform:desktop:libfdx_desktop_jvm_vulkan_run
./gradlew :samples:multiplayer-webrtc:platform:desktop:libfdx_desktop_jvm_wgpu_run
./gradlew :samples:multiplayer-webrtc:platform:desktop:libfdx_desktop_jvm_d3d12_run
./gradlew :samples:multiplayer-webrtc:platform:android:libfdx_android_wgpu_jni_run
./gradlew :samples:multiplayer-webrtc:platform:android:libfdx_android_vulkan_run
./gradlew :samples:multiplayer-webrtc:platform:web:libfdx_web_webgpu_run
```

## Libraries

The Maven group is `io.github.libfdx`. Use [`webrtc_core`](webrtc/core/)
for shared transport and signaling code.
Add [`webrtc_desktop_jni`](webrtc/platform/desktop_jni/),
[`webrtc_android_jni`](webrtc/platform/android_jni/) or
[`webrtc_web`](webrtc/platform/web/) to the matching launcher. Each adapter
provides a platform factory. The server uses `webrtc_signaling_server`.

The [version catalog](gradle/libs.versions.toml) pins the libFDX libraries
and Gradle plugin. Extension snapshots default to the first seven characters
of the **fdx-webrtc** commit SHA followed by `-SNAPSHOT`. Publication is
manual. Use the same published extension version for all five artifacts.

## Verification

Run `./gradlew :check` to test the libraries and compile the sample for
desktop, Android and web. To isolate the desktop
transport, run the native loopback test.

```sh
./gradlew :webrtc:platform:desktop_jni:test
```

[`DesktopWebRtcLoopbackTest`](webrtc/platform/desktop_jni/src/test/java/io/github/libfdx/net/webrtc/desktop/DesktopWebRtcLoopbackTest.java)
starts a signaling server on an available loopback port, connects two
native peers and verifies reliable packets in both directions.
