# 🚀 Decorator Pattern — Add Behavior Dynamically

## 📌 Overview

The Decorator Pattern allows you to **add new behavior to an object dynamically** without modifying its existing code.

---

# 🧠 Problem

You have file processing:

* Encrypt
* Compress

Now new requirements:

* Add Logging
* Add Watermark
* Add Virus Scan

---

## ❌ Bad Design (Subclass Explosion)

```java
EncryptWithLogging
EncryptWithWatermark
EncryptWithLoggingAndWatermark
CompressWithLogging
...
```

👉 Problems:

* Too many classes
* Hard to maintain
* Violates Open/Closed Principle

---

# 💡 Solution: Decorator Pattern

> Wrap the object and add features dynamically

---

# 🧩 Structure

## 1. Base Component

```java
interface ProcessingStrategy {
    void process();
}
```

---

## 2. Concrete Components

```java
class Encrypt implements ProcessingStrategy {
    public void process() {
        System.out.println("Encrypting file");
    }
}
```

```java
class Compress implements ProcessingStrategy {
    public void process() {
        System.out.println("Compressing file");
    }
}
```

---

## 3. Decorator (Core)

```java
abstract class ProcessingDecorator implements ProcessingStrategy {

    protected ProcessingStrategy strategy;

    public ProcessingDecorator(ProcessingStrategy strategy) {
        this.strategy = strategy;
    }
}
```

---

## 4. Concrete Decorators

```java
class LoggingDecorator extends ProcessingDecorator {

    public LoggingDecorator(ProcessingStrategy strategy) {
        super(strategy);
    }

    public void process() {
        strategy.process(); // call original behavior
        System.out.println("Logging processing details");
    }
}
```

```java
class WatermarkDecorator extends ProcessingDecorator {

    public WatermarkDecorator(ProcessingStrategy strategy) {
        super(strategy);
    }

    public void process() {
        strategy.process(); // call original behavior
        System.out.println("Adding watermark");
    }
}
```

---

# 🚀 Usage

```java
public class Main {
    public static void main(String[] args) {

        ProcessingStrategy strategy = new Encrypt();

        // Add features dynamically
        strategy = new LoggingDecorator(strategy);
        strategy = new WatermarkDecorator(strategy);

        strategy.process();
    }
}
```

---

# 🔥 Execution Flow

```text
Encrypt
  ↓
LoggingDecorator
  ↓
WatermarkDecorator
```

### Output:

```text
Encrypting file
Logging processing details
Adding watermark
```

---

# 🧠 Key Concepts

* Decorator **HAS-A** base interface
* Decorator **implements same interface**
* Can wrap:

    * Concrete class
    * Another decorator

---

# 🔥 Benefits

* No class explosion
* Follows Open/Closed Principle
* Add features at runtime
* Flexible and extensible

---

# ⚠️ Decorator vs Strategy

| Decorator       | Strategy          |
| --------------- | ----------------- |
| Adds behavior   | Replaces behavior |
| Multiple layers | One at a time     |
| Wraps object    | Injects behavior  |

---

# 🎯 Interview Answer

> “Decorator allows adding responsibilities dynamically by wrapping objects, avoiding subclass explosion and keeping the system open for extension but closed for modification.”

---

# 🧠 Intuition

> “Instead of creating new classes for combinations, keep wrapping and adding features”

---

# 🧪 Example Thought

```text
Encrypt + Logging + Watermark
```

👉 Built as:

```java
new WatermarkDecorator(
    new LoggingDecorator(
        new Encrypt()
    )
);
```


NOTE:
🔥 Key understanding

👉 Variable a always points to top object only

👉 But inside:

C holds B
B holds A
🧠 Why your version was slightly off

You wrote:

a -> c -> b -> a

👉 Last a is confusing because:

It's not the variable anymore
It's the original object
🎯 Clean rule

“Variable points to outermost object, inner objects are chained via references”

🧠 Now connect to Decorator
strategy = new Encrypt();
strategy = new LoggingDecorator(strategy);
strategy = new WatermarkDecorator(strategy);

👉 Same structure:

strategy → Watermark
↓
Logging
↓
Encrypt
🧠 FINAL clarity (this is the moment)

You are NOT replacing objects
You are wrapping objects
