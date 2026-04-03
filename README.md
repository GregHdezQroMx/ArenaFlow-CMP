# ArenaFlow-CMP 🏟️

**ArenaFlow-CMP** is a next-generation Fan Experience application built with **Compose Multiplatform (CMP)**. 
Designed for modern stadiums, it integrates cutting-edge technologies like Ultra-Wideband (UWB) for indoor navigation and biometric security for seamless ticket access.

## 🚀 Key Features
- **Spatial Connectivity**: High-precision indoor navigation using UWB and BLE to guide fans to their seats.
- **Biometric Security**: Secure and fast ticket authorization via Face/Fingerprint ID.
- **Atomic Payments**: Integrated snack and merchandise purchases with Stripe SDK.
- **Event & Ticket Management**: Real-time access to stadium events and digital primary tickets.
- **Enterprise-Ready Architecture**: Multi-module shared core with Feature-by-Package organization, ready for Admin Dashboards and Server-side integration.

## 🛠️ Tech Stack
- **UI**: Jetpack Compose Multiplatform.
- **Architecture**: MVVM with Clean Architecture principles.
- **DI**: Koin for Dependency Injection.
- **State**: Reactive UI using StateFlow and Kotlin Coroutines.
- **Hardware**: `androidx.core.uwb`, `androidx.biometric`.

## 🏗️ Project Structure
- `:composeApp`: The main UI module and entry point for Android and iOS.
- `:shared`: The central business core containing all feature logic:
    - `auth`: Identity and Biometrics.
    - `events`: Ticket and Stadium Event management.
    - `spatial`: UWB and BLE scanning logic for seat discovery.
    - `payments`: Stripe-powered commerce flow and order management.

## 🗺️ Roadmap
See [ROADMAP.MD](ROADMAP.MD) for the detailed execution plan and current development phase.
