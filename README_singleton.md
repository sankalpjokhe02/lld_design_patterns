# Thread-Safe Singleton in Java

## What It Is

A singleton is a design pattern that ensures:

- only one instance of a class exists
- the whole program uses that same shared instance

## Why `static` Is Needed

The singleton instance must belong to the class itself, not to an object.

```java
private static JudgeAnalytics instance;
```

If it is not `static`, a `static` method like `getInstance()` cannot access it properly.

## Why the Original Version Was Wrong

- `judgeAnalytics` was not `static`
- `getInstance()` tried to call a no-argument constructor that did not exist
- the code was not thread-safe

## Thread-Safe Version

```java
class JudgeAnalytics {
    private static final JudgeAnalytics INSTANCE = new JudgeAnalytics();

    int run = 0;
    int submit = 0;

    private JudgeAnalytics() {
    }

    public static JudgeAnalytics getInstance() {
        return INSTANCE;
    }
}
```

## Why This Is Thread-Safe

- Java loads a class only once per classloader
- static initialization is handled safely by the JVM
- `INSTANCE` is created once and shared everywhere

## Why `final` Helps

```java
private static final JudgeAnalytics INSTANCE = new JudgeAnalytics();
```

- `final` means the reference cannot be reassigned after initialization
- once `INSTANCE` points to the singleton object, it will always point to that same object
- this prevents accidental replacement of the singleton later in the code

Internally, this helps make the design safer and clearer:

- the JVM initializes the static field once during class loading
- `final` guarantees the reference stays stable after that
- readers of the code can trust that `getInstance()` will always return the exact same object

Important note:

- `final` protects the reference, not the object's internal state
- fields like `run` and `submit` can still change unless you add extra synchronization or use atomic types

## Usage

```java
JudgeAnalytics analytics = JudgeAnalytics.getInstance();
analytics.run++;
analytics.submit++;
```

## Best Practice Note

If you only need a singleton in Java, eager initialization like this is simple, safe, and usually preferred unless you specifically need lazy loading.
