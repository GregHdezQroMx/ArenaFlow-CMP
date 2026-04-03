# ArenaFlow-CMP 🏟️

**ArenaFlow-CMP** is a next-generation Fan Experience application built with **Compose Multiplatform (CMP)**. 
Designed for modern stadiums, it integrates cutting-edge technologies like Ultra-Wideband (UWB) for indoor navigation and biometric security for seamless ticket access.

## 🚀 Key Features
- **Spatial Connectivity**: High-precision indoor navigation using UWB and BLE to guide fans to their seats.
- **Biometric Security**: Secure and fast ticket authorization via Face/Fingerprint ID.
- **Atomic Payments**: Integrated snack and merchandise purchases with Stripe SDK.
- **Clean Architecture**: Multi-module architecture (Domain, Data, UI) for scalability and testability.

## 🛠️ Tech Stack
- **UI**: Jetpack Compose Multiplatform.
- **Architecture**: MVVM with Clean Architecture principles.
- **DI**: Koin for Dependency Injection.
- **State**: Reactive UI using StateFlow and Kotlin Coroutines.
- **Hardware**: `androidx.core.uwb`, `androidx.biometric`.

## 🏗️ Project Structure
- `:composeApp`: The main UI module and entry point.
- `:feature-spatial`: UWB and BLE scanning logic for seat discovery.
- `:feature-auth`: Identity management and biometric ticket validation.
- `:feature-payments`: Simulation of the Stripe-powered commerce flow.

## 🗺️ Roadmap
See [ROADMAP.MD](ROADMAP.MD) for the detailed execution plan and current development phase.
