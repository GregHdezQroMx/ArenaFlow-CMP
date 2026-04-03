# 🗺️ ArenaFlow-CMP Execution Roadmap

This Roadmap defines the technical sequence to build the Fan Experience using Clean Architecture and CMP.

## 🟢 Phase 1: Core Foundation & Modularization (COMPLETED) ✅
- [x] Initial project setup (JetBrains Wizard).
- [x] Modules declared: `:composeApp`, `:feature-auth`, `:feature-spatial`, and `:feature-payments`.
- [x] Global dependency configuration (Koin, Compose, UWB, Biometrics) in `libs.versions.toml`.
- [x] Android permissions (UWB, Bluetooth) and Application class registration.
- [x] Basic project documentation (`README.md`, `ROADMAP.MD`).

## 🟡 Phase 2: Domain Layer (The Contract) 🛠️
*Goal: Define business rules without framework dependencies.*
- [ ] **Spatial Module**: Define `SpatialRepository` interface and `UwbPosition` model.
- [ ] **Auth Module**: Define `AuthRepository` interface and `AuthState` states.
- [ ] **Payments Module**: Define `PaymentRepository` interface and transaction models.

## 🟠 Phase 3: Data Layer & Frameworks (Hardware & SDKs)
*Goal: Implement contracts using real APIs.*
- [ ] **UWB Implementation**: `AndroidSpatialRepository` using `androidx.core.uwb`.
- [ ] **Biometrics Implementation**: `AndroidAuthRepository` using `androidx.biometric`.
- [ ] **Stripe Simulation**: Implement mock/real payment SDK logic.

## 🔵 Phase 4: Dependency Injection (The Glue)
*Goal: Connect Domain and Data using Koin.*
- [ ] Per-feature `KoinModule` configuration.
- [ ] `expect/actual` implementation for platform modules (Android/iOS).
- [ ] Initialization in `ArenaApplication` (Android).

## 🟣 Phase 5: Presentation Layer (UI & StateFlow)
*Goal: Reactivity and user experience.*
- [ ] **ViewModels**: Implement `SpatialViewModel`, `AuthViewModel` with StateFlow.
- [ ] **UI Components**:
    - [ ] `SeatCompassScreen` (UWB Compass).
    - [ ] `AuthScreen` (Biometrics).
    - [ ] `PaymentCheckout` (Stripe UI).

## ⚪ Phase 6: Integration & Polish
- [ ] Inter-feature navigation.
- [ ] Global error handling and loading states.
- [ ] Technical architecture documentation.
