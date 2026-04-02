# ArenaFlow-CMP 🏟️

**ArenaFlow-CMP** is a high-performance Proof of Concept (PoC) designed for the Sports & Entertainment industry. Built with **Compose Multiplatform (CMP)**, it demonstrates a unified fan experience by integrating advanced hardware connectivity, biometric security, and atomic financial transactions.

## 🎯 Project Goals
To validate the technical feasibility of a high-traffic mobile application handling:
* **Spatial Awareness:** Precise fan localization within a stadium using Ultra-Wideband (UWB).
* **Frictionless Payments:** Native ticketing and in-app purchases powered by Stripe.
* **Biometric Security:** Secure access control using native biometric authentication.

## 🛠️ Tech Stack
* **Core:** Kotlin Multiplatform (KMP) & Compose Multiplatform (CMP).
* **Architecture:** MVVM (Model-View-ViewModel) with Clean Architecture principles.
* **Dependency Injection:** Koin.
* **Reactive Programming:** Kotlin Coroutines & Flow (StateFlow/SharedFlow).
* **Hardware APIs:** `androidx.core.uwb`, Bluetooth Low Energy (BLE), and Biometric Prompt.
* **Local Persistence:** Room (Multiplatform) for offline ticket access.

## 📦 Module Structure
- `:composeApp`: Shared UI (Android/iOS) and core navigation logic.
- `:feature-spatial`: UWB proximity engine and Angle of Arrival (AoA) calculations.
- `:feature-ticketing`: Biometric-protected ticket management and visualization.
- `:feature-payments`: Stripe SDK integration for atomic payment flows.

## 🚀 Getting Started
1. Clone the repository.
2. Configure your Stripe API keys in `local.properties`.
3. Run `./gradlew :composeApp:run` for Desktop or use Android Studio to deploy to a physical device (UWB requires hardware support).