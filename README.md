# Ridewise: Modular Ride-Sharing CLI System

A premium Java-based Command Line Interface (CLI) implementation of a **Modular Ride-Sharing System** designed to demonstrate advanced **Low-Level Design (LLD)** concepts, clean architecture layers, and **SOLID** principles.

---

## 🚀 Key Features

* **Rider Registry**: Register riders with spatial coordinates (X, Y).
* **Driver & Fleet Management**: Register drivers, set vehicle classes (`BIKE`, `AUTO`, `CAR`), and track availability.
* **Proximity & Workload Matching**: Assign rides dynamically using customizable driver-matching strategies.
* **Smart Fare Calculation**: Dynamically compute fares using pluggable pricing strategies based on travel parameters (e.g., long-distance automatic upgrades).
* **Ride Lifecycle Tracking**: Comprehensive state changes from `REQUESTED` to `ASSIGNED`, `COMPLETED`, or `CANCELLED`.
* **Receipt & Invoice Audits**: Detailed receipt printouts containing transaction timestamps, booking reference codes, and billing calculations.

---

## 🏗️ Architecture & Layer Design

The codebase is structured around a decoupled, layered design to ensure low coupling and high cohesion:

```mermaid
graph TD
    Main[Main CLI Controller] --> Service[Service Layer]
    Service --> Repository[In-Memory Repositories]
    Service --> Strategy[Strategy & Algorithms]
    Strategy --> Model[Domain Entities]
    Repository --> Model
    Config[AppConfig Container] --> Service
    Config --> Repository
```

### Directory Structure
* `model/`: Plain Old Java Objects (POJOs) defining core entities (`Rider`, `Driver`, `Ride`, `FareReceipt`) and Enums (`RideStatus`, `VehicleType`).
* `repository/`: In-memory data store abstractions isolating service logic from data storage.
* `service/`: Core business handlers coordinate workflows (`RiderService`, `DriverService`, `RideService`).
* `strategy/`: Decoupled interfaces and implementations for modular matching and pricing.
* `utils/`: Concurrency-safe ID generators.
* `config/`: The dependency injection container (`AppConfig`) that wires components.

---

## 🛠️ Design Patterns & Principles (SOLID)

### 1. Single Responsibility Principle (SRP)
Each class is focused on one concern. Models capture state; repositories manage persistence collections; strategies execute algorithms; services direct business rules; and `Main` interacts with CLI users.

### 2. Open-Closed Principle (OCP)
Adding new matching behaviors or pricing tiers requires zero modifications to `RideService`. Simply implement the respective interface:
* **Ride Matching Strategy**: Implement `RideMatchingStrategy` (e.g., `NearestDriverStrategy`, `LeastActiveDriverStrategy`).
* **Fare Calculation Strategy**: Implement `FareStrategy` (e.g., `DefaultFareStrategy`, `PeakHoursStrategy`).

### 3. Liskov Substitution Principle (LSP)
All matching strategies are fully interchangeable. The caller in `RideService` can invoke `findDriver` without worrying about the concrete implementation details, as all strategies strictly filter matching drivers based on the correct requested `VehicleType`.

### 4. Interface Segregation Principle (ISP)
Interfaces are small and focused. `RideMatchingStrategy` has exactly one method for selecting drivers, and `FareStrategy` has exactly one method for computing fares.

### 5. Dependency Inversion Principle (DIP)
High-level service classes depend on abstract strategy interfaces rather than concrete algorithm implementations. Concrete strategies are dynamically injected at runtime.

### 6. DRY & KISS Principles
* **DRY (Don't Repeat Yourself)**: Base rates are declared directly within the `VehicleType` enum constants, eliminating duplicate rates across pricing strategies.
* **KISS (Keep It Simple, Stupid)**: Avoids heavy frameworks or databases, relying on in-memory maps and an elegant, manual dependency configuration via `AppConfig`.

---

## 🚦 Getting Started

### Prerequisites
* Java Development Kit (JDK 17 or higher)

### Compilation
Compile the project from the root folder:
```bash
javac -d out -sourcepath src src/com/airtribe/ridewise/main/Main.java
```

### Running the Application
Launch the CLI system:
```bash
java -cp out com.airtribe.ridewise.main.Main
```

---

## 📝 CLI Walkthrough Example
```text
=== MAIN MENU ===
1. Register Rider | 2. Register Driver | 3. Show Available Drivers | 4. Book a Ride | 5. Complete Ride | 6. Audit History | 7. Exit
Select operational command (1-7): 1
Enter Rider Full Name: Alice
Enter Starting X & Y (spaces): 0.0 0.0
✔ Saved under Profile ID: 3000

Select operational command (1-7): 2
Enter Driver Full Name: Bob
Enter Spatial X & Y (spaces): 1.5 2.0
Enter Operating Tier (BIKE, AUTO, CAR): CAR
✔ Saved under Fleet ID: 1000

Select operational command (1-7): 4
Enter Rider ID: 3000
Enter Destination Distance (km): 8.5
Select Requested Tier Class (BIKE, AUTO, CAR): CAR
Booking Confirmed! Ride ID: 2000 -> Driver Bob is en route in a CAR
Transaction ID: 2000 | Booking Status: ASSIGNED
```