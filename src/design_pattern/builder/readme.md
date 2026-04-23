# 🚀 Builder Pattern — User Example

## 📌 Problem

* Too many optional fields
* Constructor explosion
* Unclear object creation

---

# 💡 Solution

Use Builder Pattern to construct object step-by-step

---

# 🧩 Implementation

```java
public class User {

    // 🔹 Fields (Immutable)
    private final String id;
    private final String name;
    private final String email;
    private final String phone;

    // 🔹 Private Constructor
    private User(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.email = builder.email;
        this.phone = builder.phone;
    }

    // 🔹 Getters (optional)
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    // 🔥 Builder Class (Static Inner Class)
    public static class Builder {

        // 🔹 Mandatory fields
        private final String id;
        private final String name;

        // 🔹 Optional fields
        private String email;
        private String phone;

        // 🔹 Constructor for mandatory fields
        public Builder(String id, String name) {
            this.id = id;
            this.name = name;
        }

        // 🔹 Optional setters (fluent style)
        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        public Builder setPhone(String phone) {
            this.phone = phone;
            return this;
        }

        // 🔹 Build method
        public User build() {
            return new User(this);
        }
    }
}
```

---

# 🚀 Usage

```java
public class Main {
    public static void main(String[] args) {

        User user = new User.Builder("1", "Ranjeet")
                            .setEmail("ranjeet@gmail.com")
                            .setPhone("9999999999")
                            .build();

        System.out.println(user.getName());
    }
}
```

---

# 🎯 Key Points

* Mandatory fields → constructor
* Optional fields → setter methods
* build() → final object creation
* Object is **immutable**

---

# 🧠 Interview Explanation

> “Builder pattern helps construct complex objects step-by-step, especially when there are many optional fields. It avoids constructor explosion and improves readability while ensuring immutability.”

---

# 🔥 Intuition

> “Instead of passing everything at once, build object gradually and safely”
