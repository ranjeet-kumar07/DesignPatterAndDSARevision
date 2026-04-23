# 🚀 File Processing System (Factory + Strategy + Observer)

## 📌 Patterns Used

* Factory → File creation
* Strategy → File processing
* Observer → Post-processing actions

---

# 🧩 1. File Abstraction

```java
interface File {
    String getType();
}
```

```java
class PDFFile implements File {
    public String getType() {
        return "PDF";
    }
}
```

```java
class WordFile implements File {
    public String getType() {
        return "WORD";
    }
}
```

---

# 🏭 2. Factory (File Creation)

```java
class FileFactory {

    public static File create(String type) {

        if (type.equalsIgnoreCase("PDF")) {
            return new PDFFile();

        } else if (type.equalsIgnoreCase("WORD")) {
            return new WordFile();
        }

        throw new IllegalArgumentException("Invalid file type");
    }
}
```

---

# ⚙️ 3. Strategy (Processing)

```java
interface ProcessingStrategy {
    void process(File file);
}
```

```java
class CompressStrategy implements ProcessingStrategy {
    public void process(File file) {
        System.out.println("Compressing " + file.getType());
    }
}
```

```java
class EncryptStrategy implements ProcessingStrategy {
    public void process(File file) {
        System.out.println("Encrypting " + file.getType());
    }
}
```

---

# 👀 4. Observer (Post Actions)

```java
interface Observer {
    void update(File file);
}
```

```java
class LoggerObserver implements Observer {
    public void update(File file) {
        System.out.println("Logging processed file: " + file.getType());
    }
}
```

```java
class NotificationObserver implements Observer {
    public void update(File file) {
        System.out.println("Notifying user for file: " + file.getType());
    }
}
```

---

# 🎯 5. FileProcessor (Orchestrator)

```java
import java.util.*;

class FileProcessor {

    private List<Observer> observers = new ArrayList<>();
    private ProcessingStrategy strategy;

    public FileProcessor(ProcessingStrategy strategy) {
        this.strategy = strategy;
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void process(File file) {

        // Apply processing strategy
        strategy.process(file);

        // Notify observers
        notifyObservers(file);
    }

    private void notifyObservers(File file) {
        for (Observer observer : observers) {
            observer.update(file);
        }
    }
}
```

---

# 🚀 6. Main (Client)

```java
public class Main {
    public static void main(String[] args) {

        // Step 1: Create File using Factory
        File file = FileFactory.create("PDF");

        // Step 2: Choose Strategy
        ProcessingStrategy strategy = new EncryptStrategy();

        // Step 3: Create Processor
        FileProcessor processor = new FileProcessor(strategy);

        // Step 4: Add Observers
        processor.addObserver(new LoggerObserver());
        processor.addObserver(new NotificationObserver());

        // Step 5: Process File
        processor.process(file);
    }
}
```

---

# 🎯 Summary

| Concern          | Pattern       |
| ---------------- | ------------- |
| File creation    | Factory       |
| Processing logic | Strategy      |
| Post actions     | Observer      |
| Flow control     | FileProcessor |

---

# 🧠 Interview Explanation

> “I used Factory to create file objects based on type, Strategy to encapsulate different processing behaviors, and Observer to handle post-processing actions. The FileProcessor orchestrates the entire flow while keeping responsibilities decoupled.”
