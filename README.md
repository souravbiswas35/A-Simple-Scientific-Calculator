# 🔬 Java Simple Scientific Calculator

A simple Scientific Calculator built using Java Swing.  
This project demonstrates GUI development, modular design and mathematical computation logic.

![Java](https://img.shields.io/badge/Language-Java-red)
![GUI](https://img.shields.io/badge/GUI-Swing-blue)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen)

---

## ✨ Features

### 🧮 Basic Operations
- Addition
- Subtraction
- Multiplication
- Division
- Decimal support

### 📐 Scientific Functions
- Trigonometry → sin, cos, tan
- Logarithm → log₁₀(x)
- Powers → x², x³
- Exponential → eˣ
- Square root → √x
- Factorial → x!

### 🖥 UI Features
- Clean grid layout for button alignment
- Color-coded functional buttons
- Delete (DEL) button
- All Clear (AC) button
- Power toggle (O/C)
- Styled Swing interface

---

## 🧱 Project Structure
```
src/
 ├── Main.java        → Entry point
 ├── UI.java          → GUI + Event handling
 └── Calculator.java  → Mathematical logic engine
assets/
 └── Screenshot.png   → Preview image for README
```

---

## ▶️ Run Locally

### Compile
```bash
javac src/*.java
```

### Run
```bash
java -cp src Main
```

---

## 📦 Run Using JAR (Recommended)
1. Download the `.jar` file from the Releases section  
2. Double click it  
   OR run:
```bash
java -jar Calculator.jar
```

---

## 📸 Preview
![Calculator Preview](assets/Screenshot.png)

---

## 🧠 Implementation Details
- Uses `java.lang.Math` library for high-precision calculations
- Trigonometric functions operate in radians (Java default)
- Factorial implemented manually using iterative logic
- Uses `double` datatype for floating-point accuracy

---

## 🎯 Learning Outcomes
- Java GUI development (Swing)
- Event-driven programming
- Object-oriented programming (OOP) architecture
- Separation of concerns

---

## 🚀 Future Improvements
- Keyboard input support
- Dark mode toggle
- Expression parsing (handle multiple operations at once)

---

## 👨‍💻 Author
**Sourav Biswas**  

