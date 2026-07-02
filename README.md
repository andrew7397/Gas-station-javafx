# Gas Station Simulator — Java + JavaFX + MongoDB

A desktop application simulating the management of a **fuel distribution station**, built with **JavaFX** for the UI and **MongoDB** for persistence. The project applies two classic OOP design patterns: **Strategy** and **Memento**.

## Class Diagram

![Class Diagram](../class%20diagram.png)

## Features

- **User interface**: interactive JavaFX GUI with FXML and CSS styling
- **Fuel management**: three tank types (benzina, diesel, GPL) with real-time level tracking
- **Admin panel**: admin role for purchasing fuel, setting prices and monitoring consumption
- **Payments**: cash or credit card, interchangeable at runtime via Strategy pattern
- **Undo refueling**: full undo support for refueling operations via Memento pattern
- **Persistence**: transactions and consumption data stored in MongoDB

## Design Patterns

### Strategy — Payment methods
`PagamentoStrategy` defines the payment interface. `Banconote` (cash) and `CartaDiCredito` (credit card) are concrete strategies selected at runtime, making it trivial to add new payment methods without touching business logic.

### Memento — Undo refueling
`rifornimentoObj` acts as the Memento, capturing the full state of a refueling request (fuel type, quantity, payment). `Originator` saves and restores this state, enabling complete undo of the last operation.

## Project structure

```
src/
├── application/
│   ├── Main.java               # JavaFX entry point
│   ├── Admin.java              # Singleton admin, manages prices and stock
│   ├── Distributore.java       # Fuel dispenser, delegates to Admin
│   ├── Serbatoio.java          # Tank (fuel level, capacity)
│   ├── Consumi.java            # Consumption tracking
│   ├── Transazioni.java        # Transaction model + MongoDB storage
│   ├── SampleController.java   # Main UI controller
│   ├── ControllerAdmin.java    # Admin panel controller
│   ├── Sample.fxml             # Main screen layout
│   └── AdminScene.fxml         # Admin screen layout
├── PatternStrategy/
│   ├── PagamentoStrategy.java  # Payment interface
│   ├── Banconote.java          # Cash payment
│   └── CartaDiCredito.java     # Credit card payment
├── Memento/
│   ├── Originator.java         # Saves and restores refueling state
│   └── rifornimentoObj.java    # Memento object
└── images/                     # UI assets
```

## Requirements

- Java 8+ with JavaFX
- MongoDB running locally (default port 27017)
- Dependencies (included as `.jar` in `javafaker/`):
  - `mongo-java-driver-3.2.2.jar`
  - `javafaker-0.12.jar`

## Run

Import the project in Eclipse (or any Java IDE), add the JARs to the build path, and run `Main.java`.

## Academic context

Developed as a project for the **Object-Oriented Programming (P3)** course — B.Sc. in Computer Science, University of Naples Parthenope.
