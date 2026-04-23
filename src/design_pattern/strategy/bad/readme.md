# ❌ Strategy Pattern — Bad Design Example

## 📌 Overview

This module demonstrates a **bad design approach** for handling payment logic using conditional statements (`if-else`).

The goal is to understand:

* What goes wrong with this approach
* Why it doesn’t scale
* How to build intuition to identify such problems

---

## 💻 Current Implementation

```java
public void payment(String type, double amount) {
    if (type.equals("CARD")) {
        // Card logic
    } else if (type.equals("UPI")) {
        // UPI logic
    } else if (type.equals("WALLET")) {
        // Wallet logic
    } else {
        throw new IllegalArgumentException("Invalid payment type");
    }
}
```

---

## 🚨 Problems in This Design

### 1. ❌ Violates Open/Closed Principle (OCP)

> Software should be open for extension, closed for modification.

* Adding a new payment type (e.g., `CRYPTO`) requires modifying this method
* Existing tested code is changed → risk of breaking functionality

---

### 2. ❌ Violates Single Responsibility Principle (SRP)

This class is responsible for:

* Orchestrating payment flow ✅
* Implementing payment logic ❌

👉 One class handling multiple responsibilities

---

### 3. ❌ Tight Coupling

```java
if (type.equals("CARD"))
```

* Logic depends on string values
* No compile-time safety
* Prone to runtime errors (typos, invalid inputs)

---

### 4. ❌ Not Object-Oriented (Procedural Style)

Instead of:

```java
object.doWork();
```

We are doing:

```java
if (type == ...)
```

👉 Behavior is controlled externally instead of being owned by objects

---

### 5. ❌ Hard to Extend

Adding new features like:

* Discounts
* Logging
* Region-based pricing

Leads to:

```java
if (type == CARD && user == PREMIUM && region == US)
```

👉 Condition explosion 😵

---

### 6. ❌ Hard to Test

* Cannot test payment logic independently
* Everything is tightly coupled inside one method

---

### 7. ❌ Fragile Code

* Small mistakes (like incorrect `if-else` structure) can break logic
* Difficult to debug as conditions grow

---

## 🔥 Root Problem

> The design is based on **type-based branching**

```java
if (type == X)
```

Instead of:

> **behavior-based delegation**

```java
object.doSomething();
```

---

## 🧠 How to Build Intuition

### Step 1: Look for a verb (action)

Examples:

* `pay()`
* `execute()`
* `calculate()`

---

### Step 2: Ask — Does behavior change?

| Type   | Behavior       |
| ------ | -------------- |
| CARD   | Card payment   |
| UPI    | UPI payment    |
| WALLET | Wallet payment |

👉 Same action (`pay`) → different implementations

---

### Step 3: Ask — Will it grow?

* New payment types? ✅ YES
* New logic? ✅ YES

---

### 🚀 Trigger Condition

If you see:

```java
if (type == A) doX();
else if (type == B) doY();
```

👉 This is a strong signal that:

> Behavior is changing → Candidate for Strategy Pattern

---

## 🎯 Key Takeaway

> ❌ Type decides behavior (bad design)
> ✅ Object encapsulates behavior (good design)

---

## 📌 Summary

| Problem             | Impact           |
| ------------------- | ---------------- |
| OCP violation       | Hard to extend   |
| SRP violation       | Hard to maintain |
| Tight coupling      | Fragile code     |
| Condition explosion | Unscalable       |
| Procedural logic    | Poor OOP design  |

---

## 🚀 Next Step

Refactor this design using:

* Strategy Pattern
* Behavior abstraction
* Composition over conditionals
