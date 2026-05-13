<p align="center">
  <img src="./assets/Gemini_Generated_Image_27588k27588k2758.png" width="200" alt="Gandha-Siri Logo">
</p>

# Gandha-Siri: Precision Sandalwood Estate Management

Gandha-Siri is a specialized Android application designed for high-value sandalwood plantation management. It provides foresters and estate owners with a comprehensive digital twin of their plantation, combining real-time biological analytics, geospatial tracking, and hardware-integrated security features.

## Application Overview

The platform serves as a central hub for monitoring the lifecycle of sandalwood saplings from plantation to harvest. By leveraging persistent data storage and biological simulation engines, Gandha-Siri enables data-driven decision-making to maximize heartwood yields and ensure the physical security of the assets.

## User Interface

<p align="center">
  <img src="./assets/dashboard.png" width="30%" alt="Dashboard Screen">
  <img src="./assets/tree_details.png" width="30%" alt="Tree Details Screen">
  <img src="./assets/security.png" width="30%" alt="Security Screen">
</p>

## Core Features

### Real-Time Analytics Dashboard
The dashboard provides a high-level overview of the estate's performance. It features a reactive bento-grid layout displaying key metrics including average health scores, total tree counts, and soil moisture levels. The data is synchronized across the platform via a persistent Room database layer.

### Interactive Geospatial Mapping
A dedicated visualization module maps individual saplings onto a satellite-view interface. Each tree is represented by a pulsing marker that indicates its health status through color-coded visual cues, allowing for immediate identification of priority zones.

### Biological Inventory Management
The inventory system maintains a detailed digital record for every tree. Users can track:
- Historical growth data (circumference/girth) over multiple years.
- Estimated heartwood percentage based on age-growth algorithms.
- Soil profiles including pH, nitrogen, and phosphorus levels.
- Precise GPS coordinates and altitude data.

### Security Shield and Panic System
Designed for emergency response, the security module includes a hardware-integrated panic system. It utilizes a long-press trigger with haptic feedback to alert estate guards or headquarters instantly in the event of unauthorized access or environmental threats.

### Intelligent Health Logging
The health log functionality allows field workers to record new measurements. Upon entry, the system automatically re-calculates biological estimates and updates the plantation-wide health averages reactively.

## Technical Specifications

- Architecture: Modern Android Architecture Components (MVVM, Repository Pattern).
- UI Framework: Jetpack Compose with Material Design 3.
- Persistence: Room Database with Reactive Flows.
- Dependency Injection: Dagger-Hilt.
- Image Processing: Coil (Image loading) and modern CameraX/FileProvider integration.
- Hardware Integration: Android Vibrator Service for emergency haptic signaling.

## Project Structure

- app/src/main/java/com/gandhasiri/app/data: Local persistence layer and data repositories.
- app/src/main/java/com/gandhasiri/app/ui: Jetpack Compose screens, components, and design system.
- app/src/main/java/com/gandhasiri/app/navigation: Navigation graph and session management.
- app/src/main/res/xml: Security and file sharing configurations.

## Setup and Installation

1. Ensure Android Studio Ladybug or later is installed.
2. Clone the repository and sync the Gradle files.
3. The application requires CAMERA and VIBRATE permissions for core functionality.
4. Run the application on a physical device to utilize the hardware haptic features.

---
Developed for the Gandha-Siri Forest Management Initiative.
