# BTC Tool Miner

> **Experimental software:** BTC Tool Miner is in an experimental, early-alpha state and is intended for testing and development only. It is not production-ready; use it at your own risk.

> **Important: two separate APK builds are required.** Use the **ARMv7/API17
> APK** for 32-bit ARMv7 devices. Use the **ARM64/x86_64 APK** for modern
> 64-bit ARM and x86 devices. These APK variants are not interchangeable.

This repository is a fork of the upstream BTC Android Miner project:
https://github.com/VirtusVerbis/BTC_Anrdoid_Miner

The project was modified using **OpenClaw**, with **GPT-5.6-Luna** and a local
**Qwen3.8 27B** model.

BTC Tool Miner is an **early alpha** Android project. It is intended for
testing and development, not for production use. Testers are very welcome:
real-device feedback helps us build a reliable compatibility and device list.

## Build

The project must be built with **Gradle**. Use the included Gradle wrapper so
the configured Gradle version is used consistently:

```bash
./gradlew assembleDebug
```

The generated debug APK is located at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

For the legacy ARMv7/API 17 build, check out `legacy-api17-armv7` and run the
appropriate Gradle task configured for that branch, for example:

```bash
./gradlew assembleArmv7Release
```

Android Studio, a compatible JDK, the Android SDK, and the required NDK/build
tools may be needed depending on the selected build variant.

## Compatibility targets

The current target is Android **4.4.2 or newer** (API 19+), although this is an
early alpha and compatibility is not guaranteed on every device. The project
includes build targets for these CPU architectures:

- ARMv7
- ARM64
- x86

Please report the exact device model, Android version, CPU architecture, build
variant, and observed result when testing.

## Tested devices

Initial testing has been performed on:

- Lenovo Tab M10
- Amazon Fire HD 10 (11th generation)
- Samsung Galaxy S3 mini (GT-I8200N)
- Huawei P10 lite

This list is incomplete. Additional devices and test reports are welcome.

## License

This project is released under the **MIT License**. See [LICENSE](LICENSE).
