# Java Concepts & Reference

## OOP Concepts

| Concept | Description |
|---|---|
| **Class** | Blueprint of an object |
| **Object** | Instance of a class (has state and behaviour) |
| **Encapsulation** | Binding of data and methods together |
| **Inheritance** | Inheriting properties and methods from a parent class |
| **Polymorphism** | Method overriding and method overloading |
| **Abstraction** | Hiding implementation details, showing only functionality |

---

## Java Data Types

### Primitive Data Types

| Type | Description |
|---|---|
| `byte` | 8-bit integer |
| `short` | 16-bit integer |
| `int` | 32-bit integer |
| `long` | 64-bit integer |
| `float` | 32-bit floating point |
| `double` | 64-bit floating point |
| `boolean` | true / false |
| `char` | Single character |

### Non-Primitive Data Types

- `String`
- Arrays
- Classes
- Interfaces

---

## Collections Framework

```
Collection
├── List       → ArrayList, LinkedList, Vector, Stack
├── Queue      → PriorityQueue, Deque
└── Set        → HashSet, LinkedHashSet, TreeSet

Map            → HashMap, LinkedHashMap, TreeMap
```

> **Map** stores data as `key -> value` pairs.

---

## Lambda Expressions

Lambdas provide a concise way to implement functional interfaces.

### Syntax

| Type | Syntax | Notes |
|---|---|---|
| No parameters | `() -> System.out.println("Hi")` | Empty parentheses required |
| Single parameter | `x -> x * x` | Parentheses optional |
| Multiple parameters | `(a, b) -> a + b` | Parentheses required |
| Multi-line body | `(x, y) -> { int sum = x + y; return sum; }` | Braces and `return` required |

### Functional Interfaces (`java.util.function`)

| Interface | Description |
|---|---|
| `Predicate<T>` | Takes one argument, returns `boolean` (e.g., filtering) |
| `Consumer<T>` | Takes one argument, returns nothing (e.g., printing) |
| `Function<T, R>` | Takes one argument, returns a result |
| `Supplier<T>` | Takes no arguments, returns a result |

### Key Benefits

- **Conciseness** – Eliminates verbose anonymous class boilerplate
- **Readability** – Works cleanly with the Java Stream API
- **Functional Style** – Allows behavior to be passed as data
- **Efficiency** – More lightweight than anonymous classes

### Usage Constraints

- **Scope** – Lambdas can only access local variables that are `final` or effectively final
- **`this` keyword** – Inside a lambda, `this` refers to the enclosing class, not the lambda itself

---

## Java Streams (`java.util.stream`)

A **Stream** is a sequence of elements that supports functional-style operations on collections. Streams do not store data — they process it on the fly.

### Creating a Stream

```java
// From a collection
List<String> list = Arrays.asList("a", "b", "c");
Stream<String> stream = list.stream();

// From an array
Stream<String> stream = Arrays.stream(array);

// From values
Stream<String> stream = Stream.of("x", "y", "z");

// Infinite stream
Stream<Integer> stream = Stream.iterate(0, n -> n + 1);
```

### Stream Pipeline

```
Source → Intermediate Operations → Terminal Operation
```

A stream pipeline is **lazy** — intermediate operations are not executed until a terminal operation is called.

---

### Intermediate Operations (return a new Stream)

| Method | Description | Example |
|---|---|---|
| `filter(Predicate)` | Keeps elements matching the condition | `filter(x -> x > 5)` |
| `map(Function)` | Transforms each element | `map(String::toUpperCase)` |
| `flatMap(Function)` | Flattens nested streams | `flatMap(List::stream)` |
| `distinct()` | Removes duplicates | `distinct()` |
| `sorted()` | Sorts elements (natural order) | `sorted()` |
| `sorted(Comparator)` | Sorts with custom comparator | `sorted(Comparator.reverseOrder())` |
| `limit(n)` | Truncates to first `n` elements | `limit(5)` |
| `skip(n)` | Skips first `n` elements | `skip(2)` |
| `peek(Consumer)` | Performs action without consuming | `peek(System.out::println)` |

---

### Terminal Operations (trigger processing, return result)

| Method | Description | Example |
|---|---|---|
| `collect(Collector)` | Collects into a collection | `collect(Collectors.toList())` |
| `forEach(Consumer)` | Iterates each element | `forEach(System.out::println)` |
| `count()` | Returns number of elements | `count()` |
| `findFirst()` | Returns first element as `Optional` | `findFirst()` |
| `findAny()` | Returns any element as `Optional` | `findAny()` |
| `anyMatch(Predicate)` | Returns `true` if any element matches | `anyMatch(x -> x > 0)` |
| `allMatch(Predicate)` | Returns `true` if all elements match | `allMatch(x -> x > 0)` |
| `noneMatch(Predicate)` | Returns `true` if no elements match | `noneMatch(x -> x < 0)` |
| `min(Comparator)` | Returns minimum element | `min(Comparator.naturalOrder())` |
| `max(Comparator)` | Returns maximum element | `max(Comparator.naturalOrder())` |
| `reduce(identity, BinaryOperator)` | Reduces to a single value | `reduce(0, Integer::sum)` |
| `toArray()` | Collects into an array | `toArray()` |

---

### Common Examples

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

// Filter even numbers and collect to list
List<Integer> evens = numbers.stream()
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList());
// [2, 4, 6]

// Square each number
List<Integer> squares = numbers.stream()
    .map(n -> n * n)
    .collect(Collectors.toList());
// [1, 4, 9, 16, 25, 36]

// Sum all elements
int sum = numbers.stream()
    .reduce(0, Integer::sum);
// 21

// Filter, transform, and sort
List<String> names = Arrays.asList("Alice", "Bob", "Anna", "Charlie");
List<String> result = names.stream()
    .filter(name -> name.startsWith("A"))
    .map(String::toUpperCase)
    .sorted()
    .collect(Collectors.toList());
// [ALICE, ANNA]
```

### Collectors Utility

```java
Collectors.toList()          // collect to List
Collectors.toSet()           // collect to Set
Collectors.toMap(k, v)       // collect to Map
Collectors.joining(", ")     // join strings
Collectors.groupingBy(fn)    // group elements by key
Collectors.counting()        // count elements
Collectors.summingInt(fn)    // sum integer values
```

### Key Points

- Streams are **not reusable** — once consumed, a new stream must be created
- Streams are **lazy** — processing happens only when a terminal operation is called
- **Parallel streams** use `list.parallelStream()` for multi-threaded processing
- Streams do **not modify** the original collection

---

## Threads

A **Thread** is the smallest unit of execution in a Java program. The JVM runs threads concurrently.

### Creating a Thread

**Way 1 — Extend `Thread`**
```java
class MyThread extends Thread {
    public void run() {
        System.out.println("Thread running: " + Thread.currentThread().getName());
    }
}

MyThread t = new MyThread();
t.start(); // always call start(), NOT run()
```

**Way 2 — Implement `Runnable`** (preferred)
```java
class MyTask implements Runnable {
    public void run() {
        System.out.println("Runnable running");
    }
}

Thread t = new Thread(new MyTask());
t.start();
```

**Way 3 — Lambda (shortest)**
```java
Thread t = new Thread(() -> System.out.println("Lambda thread"));
t.start();
```

### Thread Lifecycle

```
NEW → RUNNABLE → RUNNING → BLOCKED/WAITING → TERMINATED
```

| State | Description |
|---|---|
| `NEW` | Thread created but not started |
| `RUNNABLE` | Ready to run, waiting for CPU |
| `RUNNING` | Currently executing |
| `BLOCKED` | Waiting to acquire a lock |
| `WAITING` | Waiting indefinitely (e.g., `wait()`) |
| `TIMED_WAITING` | Waiting for a specified time (e.g., `sleep()`) |
| `TERMINATED` | Finished execution |

### Common Thread Methods

| Method | Description |
|---|---|
| `start()` | Starts the thread |
| `run()` | Contains the task logic |
| `sleep(ms)` | Pauses thread for given milliseconds |
| `join()` | Waits for a thread to finish |
| `interrupt()` | Interrupts a sleeping/waiting thread |
| `isAlive()` | Returns `true` if thread is still running |
| `getName()` | Returns the thread name |
| `setPriority(n)` | Sets priority (1–10, default is 5) |

---

## Synchronization

When multiple threads access **shared data** simultaneously, it can cause **race conditions**. Synchronization prevents this by allowing only one thread at a time to access critical code.

### The Problem (Race Condition)
```java
int counter = 0;

// Thread 1 and Thread 2 both run this — result is unpredictable
counter++;
```

### `synchronized` Keyword

**Synchronized method:**
```java
class Counter {
    private int count = 0;

    public synchronized void increment() {
        count++; // only one thread can execute this at a time
    }

    public synchronized int getCount() {
        return count;
    }
}
```

**Synchronized block** (finer control):
```java
public void increment() {
    synchronized (this) {
        count++;
    }
}
```

### `volatile` Keyword

Ensures a variable's value is always read from **main memory**, not a thread's local cache.

```java
private volatile boolean running = true;
```

### `wait()`, `notify()`, `notifyAll()`

Used for **inter-thread communication** — must be called inside a `synchronized` block.

| Method | Description |
|---|---|
| `wait()` | Releases lock and waits until notified |
| `notify()` | Wakes up one waiting thread |
| `notifyAll()` | Wakes up all waiting threads |

```java
synchronized (lock) {
    while (!conditionMet) {
        lock.wait();       // release lock and wait
    }
    // do work
    lock.notifyAll();      // wake up waiting threads
}
```

---

## ExecutorService (`java.util.concurrent`)

**ExecutorService** manages a pool of threads so you don't have to create and destroy threads manually.

### Creating Thread Pools

```java
// Fixed pool — fixed number of threads
ExecutorService pool = Executors.newFixedThreadPool(4);

// Single thread — tasks run one at a time
ExecutorService single = Executors.newSingleThreadExecutor();

// Cached pool — creates threads as needed, reuses idle ones
ExecutorService cached = Executors.newCachedThreadPool();

// Scheduled pool — run tasks after a delay or periodically
ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
```

### Submitting Tasks

```java
ExecutorService pool = Executors.newFixedThreadPool(3);

// submit Runnable (no return value)
pool.execute(() -> System.out.println("Task running"));

// submit Callable (returns a value via Future)
Future<Integer> future = pool.submit(() -> {
    return 42;
});

System.out.println(future.get()); // blocks until result is ready → 42

pool.shutdown(); // stop accepting new tasks, finish existing ones
```

### `Future` — Async Result

| Method | Description |
|---|---|
| `get()` | Blocks and returns result when done |
| `get(timeout, unit)` | Waits up to a time limit |
| `isDone()` | Returns `true` if task is complete |
| `isCancelled()` | Returns `true` if task was cancelled |
| `cancel(true)` | Attempts to cancel the task |

### Shutdown

```java
pool.shutdown();          // graceful shutdown (waits for running tasks)
pool.shutdownNow();       // forceful shutdown (interrupts running tasks)
pool.awaitTermination(5, TimeUnit.SECONDS); // wait up to 5s for shutdown
```

---

## Concurrent Utilities (`java.util.concurrent`)

### Locks (`java.util.concurrent.locks`)

More flexible than `synchronized`.

```java
ReentrantLock lock = new ReentrantLock();

lock.lock();
try {
    // critical section
} finally {
    lock.unlock(); // always unlock in finally block
}
```

| Lock Type | Description |
|---|---|
| `ReentrantLock` | Same thread can acquire it multiple times |
| `ReadWriteLock` | Multiple readers OR one writer at a time |
| `StampedLock` | Optimistic reads for better performance |

### Atomic Variables (`java.util.concurrent.atomic`)

Thread-safe variables without using `synchronized`.

```java
AtomicInteger counter = new AtomicInteger(0);

counter.incrementAndGet();   // thread-safe ++
counter.decrementAndGet();   // thread-safe --
counter.addAndGet(5);        // thread-safe += 5
counter.get();               // read value
counter.compareAndSet(5, 10); // set to 10 only if current value is 5
```

| Class | Use |
|---|---|
| `AtomicInteger` | Thread-safe `int` |
| `AtomicLong` | Thread-safe `long` |
| `AtomicBoolean` | Thread-safe `boolean` |
| `AtomicReference<T>` | Thread-safe object reference |

### Concurrent Collections

Thread-safe alternatives to standard collections.

| Class | Replaces | Notes |
|---|---|---|
| `ConcurrentHashMap` | `HashMap` | Segment-level locking, high performance |
| `CopyOnWriteArrayList` | `ArrayList` | Safe for frequent reads, rare writes |
| `CopyOnWriteArraySet` | `HashSet` | Based on `CopyOnWriteArrayList` |
| `BlockingQueue` | `Queue` | Blocks on `put()` when full, on `take()` when empty |
| `LinkedBlockingQueue` | `LinkedList` | Optionally bounded blocking queue |
| `PriorityBlockingQueue` | `PriorityQueue` | Thread-safe priority queue |

### Synchronization Aids

| Class | Description |
|---|---|
| `CountDownLatch` | Waits until a count reaches zero |
| `CyclicBarrier` | Waits until all threads reach a barrier point |
| `Semaphore` | Controls access with a limited number of permits |
| `Exchanger` | Two threads swap data at a synchronization point |

```java
// CountDownLatch example — wait for 3 tasks to finish
CountDownLatch latch = new CountDownLatch(3);

for (int i = 0; i < 3; i++) {
    pool.execute(() -> {
        doWork();
        latch.countDown(); // decrement count
    });
}

latch.await(); // main thread waits until count = 0
System.out.println("All tasks done");
```

```java
// Semaphore example — allow max 2 threads at a time
Semaphore semaphore = new Semaphore(2);

semaphore.acquire(); // get a permit (blocks if none available)
try {
    // critical section
} finally {
    semaphore.release(); // return the permit
}
```

### Summary

```
Concurrency Tools
├── Thread / Runnable        → basic thread creation
├── synchronized / volatile  → low-level locking
├── ExecutorService          → thread pool management
├── Future / Callable        → async results
├── Locks                    → ReentrantLock, ReadWriteLock
├── Atomic                   → AtomicInteger, AtomicLong, ...
├── Concurrent Collections   → ConcurrentHashMap, BlockingQueue, ...
└── Synchronization Aids     → CountDownLatch, Semaphore, CyclicBarrier
```
