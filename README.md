#  Food Delivery Terminal — V3 (The OOP Refactor)

> A Java terminal-based food ordering system, rebuilt from the ground up using **Object-Oriented Programming (OOP)** principles.

---

#  About the Project

**Food Delivery Terminal V3** is the third iteration of a console-based food ordering application written in Java. This version is a complete **Object-Oriented Programming (OOP) refactor**, making the project cleaner, modular, reusable, and easier to maintain.

Users can browse the food menu, place multiple orders, generate an itemized bill, and automatically receive a **10% discount** when the total bill is **₹500 or more**.

---

#  Features

- 🍕 Interactive food menu with prices
- 🛒 Place multiple orders in one session
- 🧾 Generate an itemized bill
- 💸 Automatic 10% discount on orders above ₹500
- 🔄 Object-Oriented design using the four pillars of OOP
- 📦 Clean and modular project structure

---

#  Project Structure

```
Food-DeliveryTerminal-V3/
│
├── Main.java               # Entry point (menu, input handling)
├── FoodItem.java           # Food item class (Encapsulation)
├── Order.java              # Abstract base class (Abstraction)
├── SimpleOrder.java        # Normal order implementation
└── DiscountedOrder.java    # Discount order implementation
```

---

#  OOP Concepts Used

| Concept | Implementation |
|----------|----------------|
| **Encapsulation** | `FoodItem` uses private fields with getters and setters |
| **Abstraction** | `Order` is an abstract class with `calculateTotal()` |
| **Inheritance** | `SimpleOrder` and `DiscountedOrder` extend `Order` |
| **Polymorphism** | `Order` references call different implementations of `calculateTotal()` |

---

#  How to Run

## Prerequisites

- Java JDK 8 or later
- Terminal / Command Prompt

## Clone Repository

```bash
git clone https://github.com/Ayush-Coder05/Food-DeliveryTerminal-V3---The-OOP-Refactor-.git
```

## Navigate to Project

```bash
cd Food-DeliveryTerminal-V3---The-OOP-Refactor-
```

## Compile

```bash
javac *.java
```

## Run

```bash
java Main
```

---

#  Sample Output

```
=== Food Ordering System ===

1. Place Order
2. View Bill
3. Exit

Enter your choice: 1

----- MENU -----

1. Veg Pizza    ₹200
2. Burger       ₹120
3. Pasta        ₹150
4. Cold Drink   ₹50

Enter item number: 1
Enter quantity: 2

Added 2 x Veg Pizza

=== Food Ordering System ===

Enter your choice: 2

------ BILL ------

2 x Veg Pizza = ₹400

No discount applied.

Grand Total = ₹400
```

---

# 📊 Class Diagram

```
          ┌─────────────┐
          │  FoodItem   │
          ├─────────────┤
          │ - name      │
          │ - price     │
          ├─────────────┤
          │ +getName()  │
          │ +getPrice() │
          └──────┬──────┘
                 │
                 │
         ┌───────▼────────┐
         │ Order (Abstract)│
         ├─────────────────┤
         │ # item          │
         │ # quantity      │
         ├─────────────────┤
         │ +calculateTotal()│
         └───────┬─────────┘
         ┌───────┴────────┐
         │                │
 ┌───────▼────────┐ ┌──────▼──────────┐
 │ SimpleOrder    │ │ DiscountedOrder │
 ├────────────────┤ ├─────────────────┤
 │calculateTotal()│ │discountPercent  │
 └────────────────┘ │calculateTotal() │
                    └─────────────────┘
```

---

#  Version History

| Version | Description |
|----------|-------------|
| **V1** | Basic procedural food ordering program |
| **V2** | Improved code organization using methods |
| **V3** | Complete OOP refactor with abstraction, inheritance, encapsulation, and polymorphism |

---

# 🛠 Built With

- Java
- Object-Oriented Programming (OOP)
- Collections Framework (ArrayList)

---
---

#  Connect With Me

 If you like this project, don't forget to **star the repository** and follow me on GitHub!

- **GitHub Profile:** https://github.com/Ayush-Coder05
- **Repository:** https://github.com/Ayush-Coder05/Food-DeliveryTerminal-V3---The-OOP-Refactor-

---

# 📄 License

This project is licensed under the **MIT License**.