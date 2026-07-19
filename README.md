# Temperature Converter (Java)

**Cognifyz Software Development Internship — Task 4**

A simple, beginner-friendly, console-based Java application that converts
temperatures between **Celsius** and **Fahrenheit**. The program presents a
menu-driven interface, validates all user input, and keeps running until the
user chooses to exit.

---

## Table of Contents

- [Features](#features)
- [Project Structure](#project-structure)
- [Requirements](#requirements)
- [How to Run](#how-to-run)
  - [Option A: Run in VS Code](#option-a-run-in-vs-code)
  - [Option B: Run from the Command Line](#option-b-run-from-the-command-line)
- [Menu Options](#menu-options)
- [Conversion Formulas](#conversion-formulas)
- [Input Validation](#input-validation)
- [Sample Output](#sample-output)
- [Code Design](#code-design)
- [Author](#author)

---

## Features

- Console-based menu with three options: Celsius → Fahrenheit,
  Fahrenheit → Celsius, and Exit.
- Reads user input safely using `Scanner`.
- **Robust input validation**:
  - Rejects non-numeric menu choices and re-prompts the user.
  - Rejects out-of-range menu choices (anything other than 1, 2, or 3).
  - Rejects non-numeric temperature values (e.g., letters or symbols) and
    re-prompts the user without crashing.
- Supports **unlimited, repeated conversions** in a single run — the program
  only stops when the user selects **Exit**.
- All converted results are displayed **rounded to 2 decimal places**.
- Clean, modular code — each responsibility (menu display, input reading,
  validation, conversion math) lives in its own method.
- No external libraries or dependencies — pure Java standard library.

---

## Project Structure

```
TemperatureConverter/
│
├── src/
│   └── TemperatureConverter.java   # Main application source code
├── README.md                       # Project documentation (this file)
├── Screenshots/                    # Folder for run screenshots
├── Output.txt                      # Sample console output
└── report.pdf                      # Internship task report
```

---

## Requirements

- **JDK 17 or above** (developed and tested on JDK 21).
- No external libraries or build tools required — just `javac` and `java`.

---

## How to Run

### Option A: Run in VS Code

1. Install the **Extension Pack for Java** in VS Code (if not already
   installed).
2. Open the `TemperatureConverter` folder in VS Code
   (`File → Open Folder...`).
3. Open `src/TemperatureConverter.java`.
4. Click the **Run** button (▶) above the `main` method, or press
   `Ctrl + F5`.
5. Interact with the program in the **integrated terminal** panel.

No configuration or modification is required — VS Code's Java extension will
detect `main()` automatically and compile/run the file directly.

### Option B: Run from the Command Line

From the `TemperatureConverter` project root:

```bash
# 1. Compile the source file
javac -d out src/TemperatureConverter.java

# 2. Run the compiled program
java -cp out TemperatureConverter
```

---

## Menu Options

```
---------------------------------------------
MENU
1. Celsius to Fahrenheit
2. Fahrenheit to Celsius
3. Exit
---------------------------------------------
Enter your choice (1-3):
```

| Option | Action                              |
|--------|--------------------------------------|
| 1      | Convert a Celsius value to Fahrenheit |
| 2      | Convert a Fahrenheit value to Celsius |
| 3      | Exit the application                  |

---

## Conversion Formulas

| Conversion            | Formula                     |
|------------------------|------------------------------|
| Celsius → Fahrenheit   | `F = (C × 9/5) + 32`        |
| Fahrenheit → Celsius   | `C = (F − 32) × 5/9`        |

---

## Input Validation

The application validates input at two points:

1. **Menu choice** — must be an integer between 1 and 3. Any non-numeric
   entry or out-of-range number triggers a friendly error message and
   another prompt, without terminating the program.
2. **Temperature value** — must be a valid numeric value (integers and
   decimals, including negative numbers, are accepted). Non-numeric input
   (e.g., `abc`) triggers a friendly error message and another prompt.

The program never crashes on invalid input — it uses `try/catch` blocks
around all numeric parsing to gracefully handle bad input and loop back for
a corrected entry.

---

## Sample Output

See [`Output.txt`](./Output.txt) for full sample console sessions,
including examples of invalid input handling. A short excerpt:

```
Enter your choice (1-3): 1
Enter temperature in Celsius: 100
100.00 C is equal to 212.00 F
```

---

## Code Design

The code is organized into small, single-purpose methods for readability
and maintainability:

| Method                        | Responsibility                                      |
|--------------------------------|------------------------------------------------------|
| `main()`                      | Runs the main program loop and menu dispatch          |
| `printMenu()`                 | Displays the menu options                             |
| `readMenuChoice()`            | Reads and validates the user's menu selection          |
| `handleCelsiusToFahrenheit()` | Orchestrates the C→F conversion workflow               |
| `handleFahrenheitToCelsius()` | Orchestrates the F→C conversion workflow               |
| `readTemperature()`           | Reads and validates a numeric temperature value         |
| `celsiusToFahrenheit()`       | Pure conversion formula (C → F)                        |
| `fahrenheitToCelsius()`       | Pure conversion formula (F → C)                        |

This separation keeps the conversion math independent of I/O logic, making
the code easy to test, extend, and understand.

---

## Author

Prepared as part of the **Cognifyz Technologies Software Development
Internship Program** — Task 4: Temperature Converter.
