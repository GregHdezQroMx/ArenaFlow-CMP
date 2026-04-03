# 🗺️ ArenaFlow-CMP Execution Roadmap

This Roadmap defines the technical sequence to build the Fan Experience using Clean Architecture and CMP.

## 🟢 Phase 1: Core Foundation & Modularization (COMPLETED) ✅
- [x] Initial project setup (JetBrains Wizard).
- [x] Shared core structure: `:shared` (Feature-by-Package).
- [x] Dependency configuration (Koin, UWB, Biometrics, Stripe) in `libs.versions.toml`.
- [x] Android permissions and Application skeleton.

## 🟡 Phase 2: Domain Layer - Business Contracts (COMPLETED) ✅
*Goal: Define business rules without framework dependencies in :shared module.*
- [x] **Spatial**: `SpatialRepository` and `UwbPosition` model.
- [x] **Auth**: `AuthRepository`, `Fan` identity model and `AuthState`.
- [x] **Events**: `EventsRepository`, `Event` and `Ticket` models (including Primary Ticket logic).
- [x] **Payments**: `PaymentRepository` and transaction models (Refunds ready).

## 🟠 Phase 3: Data Layer & Frameworks (Hardware & SDKs) 🛠️
*Goal: Implement contracts using real APIs.*
- [ ] **Auth (Android)**: Implement `AndroidAuthRepository` using `androidx.biometric`.
- [ ] **Events (Mock/Local)**: Implement `InMemoryEventsRepository` for initial data testing.
- [ ] **Spatial (Android)**: Implement `AndroidSpatialRepository` using `androidx.core.uwb`.
- [ ] **Payments (Android)**: Implement `StripePaymentRepository` (Simulation).
- [ ] **Platform Stubs (iOS)**: Basic stubs for iOS implementations in `shared/src/iosMain`.

## 🔵 Phase 4: Dependency Injection (The Glue)
*Goal: Connect Domain and Data using Koin.*
- [ ] Feature-based `KoinModule` in `:shared`.
- [ ] `expect/actual` platform modules (Android/iOS).
- [ ] Initialization in `ArenaApplication`.

## 🟣 Phase 5: Presentation Layer (UI & StateFlow)
*Goal: Reactivity and user experience.*
- [ ] **ViewModels**: `SpatialViewModel`, `AuthViewModel`, `EventsViewModel`, `PaymentViewModel`.
- [ ] **UI Components**:
    - [ ] `SeatCompassScreen` (UWB Compass).
    - [ ] `DigitalTicketScreen` (Biometric auth + QR).
    - [ ] `PaymentCheckout` (Stripe integration).

## ⚪ Phase 6: Enterprise & Full-Stack Expansion
- [ ] Preparation for Admin Dashboard (JVM/Desktop).
- [ ] Shared Domain validation for Backend (Ktor).
- [ ] Technical architecture documentation.
