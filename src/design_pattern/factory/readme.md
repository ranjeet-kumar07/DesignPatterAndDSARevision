# 🚀 Factory Pattern — From Scratch (Intuition First)

## 📌 Overview

The Factory Pattern is used to **centralize object creation** and decouple the client from concrete implementations.

---

# 🧠 Problem Statement

Initially, object creation looks simple:

```java
Vehicle v = new Car();
v.drive();
```

---

## ❌ As system grows

```java
Vehicle v;

if (type.equals("CAR")) {
    v = new Car();
} else if (type.equals("BIKE")) {
    v = new Bike();
} else if (type.equals("TRUCK")) {
    v = new Truck();
}
```

---

# 🚨 Problems

* ❌ Object creation logic scattered
* ❌ Violates Open/Closed Principle
* ❌ Tight coupling with concrete classes
* ❌ Hard to extend (add TRUCK → modify code)

---

# 🔥 Root Issue

> Object creation logic is mixed with business logic

---

# 💡 Solution: Factory Pattern

> Move object creation to a dedicated class

---

# 🧩 Implementation

## Step 1: Create abstraction

```java
interface Vehicle {
    void drive();
}
```

---

## Step 2: Concrete classes

```java
class Car implements Vehicle {
    public void drive() {
        System.out.println("Driving Car");
    }
}
```

```java
class Bike implements Vehicle {
    public void drive() {
        System.out.println("Driving Bike");
    }
}
```

```java
class Truck implements Vehicle {
    public void drive() {
        System.out.println("Driving Truck");
    }
}
```

---

## Step 3: Create Factory

```java
class VehicleFactory {

    public static Vehicle create(String type) {

        if (type.equals("CAR")) {
            return new Car();

        } else if (type.equals("BIKE")) {
            return new Bike();

        } else if (type.equals("TRUCK")) {
            return new Truck();
        }

        throw new IllegalArgumentException("Invalid type");
    }
}
```

---

## Step 4: Use Factory

```java
public class Main {
    public static void main(String[] args) {

        Vehicle v = VehicleFactory.create("CAR");
        v.drive();
    }
}
```

---

# 🔥 What Improved?

| Before                    | After                |
| ------------------------- | -------------------- |
| `new` everywhere          | Centralized creation |
| Tight coupling            | Loose coupling       |
| Hard to extend            | Easy to extend       |
| Business + creation mixed | Separated concerns   |

---

# 🧠 Key Intuition

> “Give me an object, don’t ask me how it’s created.”

---

# 🚨 When to Use Factory

Use when:

* Multiple object types exist
* Object creation is complex
* Creation depends on runtime input
* You want to reduce coupling

---

# ⚠️ When NOT to Use

* Simple object creation
* No variation in types

---

# 🔥 Real Benefits

### 1. Encapsulates complex creation

```java
new Car(engine, config, logger, metrics)
```

---

### 2. Centralized change

👉 Modify only factory when creation logic changes

---

### 3. Runtime flexibility

```java
Vehicle v = VehicleFactory.create(userChoice);
```

---

### 4. Loose coupling

👉 Client doesn’t depend on concrete classes

---

# 🧠 Mental Model

> Factory handles **object creation responsibility**

---

# 🎯 Interview Answer

> “I use Factory when object creation involves multiple types or conditions. It helps centralize instantiation logic, reduce coupling, and makes the system easier to extend.”

---

# 🧪 Practice Question

### Scenario:

```java
Payment p = new UPIPayment();
```

Now system needs:

* Card
* Wallet
* Crypto

---

### Questions:

1. What problem will arise?
2. How will Factory help?

---

# 🚀 Next Step

* Compare Factory vs Strategy vs Observer
* Apply all in a real system design
