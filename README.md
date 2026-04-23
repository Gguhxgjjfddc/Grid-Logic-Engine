# Grid-Logic-Engine

A robust, test-driven Java logic engine designed for 2D grid-based systems. This engine focuses on algorithmic state management, rule-based grid manipulation, and ensuring precise execution of move-validation logic within a tiled matrix.

## 🚀 Key Features

* Modular Logic Engine: Decoupled game rules from the UI, focusing strictly on state transitions, grid coordinate manipulation, and rule-based move validation.
* Test-Driven Development (TDD): Built using a rigorous suite of integration and unit tests (TestTask2 - TestTask7) to ensure algorithmic correctness and reliable state transitions.
* Efficient State Handling: Optimized logic for handling tile merging, boundary constraints, and grid updates.
* Clean Architecture: Structured for readability, maintainability, and scalability.

## 🛠️ Technology Stack

* Language: Java
* Development Philosophy: Test-Driven Development (TDD)
* Environment: IntelliJ IDEA

## 📂 Project Structure

`text
Grid-Logic-Engine/
├── src/
│   ├── GameLogic.java      # Core engine logic (Grid mechanics, Movement)
│   ├── Side.java           # Directional constants/Enums
│   ├── Main.java           # Entry point
│   ├── TestIntegration.java # Integration test suite
│   └── TestTask[2-7].java  # Modular test units for specific mechanics
