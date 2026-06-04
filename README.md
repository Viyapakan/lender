# Lender - University Equipment & Library Inventory System

## Project Overview
**Lender** is a professional Android mobile application developed as a final year assignment for the **Mobile Application Development (EE4353)** course at the **Faculty of Engineering, University of Sri Jayewardenepura**.

The application provides a centralized platform for students to browse and borrow equipment from various engineering laboratories (Civil, Mechanical, Computer, and Electrical) and access library resources including textbooks, research papers, and past exam papers.

---

## Assignment Details
- **Institution:** Faculty of Engineering, University of Sri Jayewardenepura
- **Course:** Mobile Application Development (EE4353)
- **Project Name:** Lender
- **Target Audience:** Engineering Students and Faculty Staff

---

## Key Features

### 1. Advanced Authentication Flow
- **Landing Screen:** Clear entry point for new and returning users.
- **Registration:** Comprehensive registration capturing Name, Reg No, Mobile, Email, and Academic Year. Features dynamic department filtering based on the student's year.
- **OTP Verification:** Secure 4-digit validation with real-time error messaging and red-themed alerts for invalid inputs.

### 2. Glassy Royal Design System
- **Glassmorphism:** Custom-built `FrostedGlassCard` components using semi-transparent backgrounds and blur effects.
- **Royal Theme:** Deep Navy, Slate Gray, and Gold color palette representing the professional academic environment.
- **Responsiveness:** Fully adaptive layouts designed to work seamlessly across different Android screen sizes and densities.

### 3. Integrated Inventory Management
- **Official Data:** Populated with 200+ unique items directly from the Faculty's inventory records (`Lender_Components.xlsx`).
- **Real-time Availability:** Status badges (Available/Out of Stock) that update immediately during runtime sessions.
- **Dynamic Borrowing:** Functional "Borrow" system that decrements stock and appends items to the user's "My Borrowings" profile.

### 4. Localization & User Experience
- **Multi-Language Support:** Functional toggle between **English**, **Sinhala**, and **Tamil**.
- **Navigation Drawer:** Quick access to User Profile, Active Borrowings, and App Settings.
- **Offline Reliability:** All core backgrounds and the app icon are stored locally for instant loading.

---

## Technical Stack

- **Languages:** 100% Kotlin
- **UI Framework:** Jetpack Compose (Declarative UI)
- **Architecture:** Clean Architecture with Package-by-Feature modularization
- **Navigation:** Jetpack Compose Navigation
- **Image Loading:** Coil (Coil3) with OkHttp support
- **State Management:** ViewModel + StateFlow + Compose State
- **Icons:** Material Icons Extended
- **Build System:** Gradle (Kotlin DSL) with Version Catalogs

---

## Project Structure

```text
├── app/
│   ├── src/main/java/com/example/lender/
│   │   ├── data/           # Models, InventoryRepository, MockRepository, Strings
│   │   ├── ui/             # Theme definitions, Common Components, Navigation Graph
│   │   └── screens/        # Feature-specific UI (Auth, Home, Catalog)
│   └── src/main/res/       # Vector assets and high-res local images
├── images/                 # Source assets (Backgrounds & Icon)
└── Lender_Components.xlsx  # Source inventory data
```

---

## Setup & Installation

1.  **Clone the Repository:** Clone this folder to your local Android SDK path.
2.  **Open in Android Studio:** Open the `lender` folder as a project.
3.  **Gradle Sync:** Ensure you have an active internet connection for the initial sync of dependencies (Compose BOM, Coil, etc.).
4.  **Run:** Deploy to a physical device or emulator running API 24+.

---

## Acknowledgments
Developed by a student of the Faculty of Engineering, University of Sri Jayewardenepura, as part of the EE4353 Mobile Application Development assignment.
