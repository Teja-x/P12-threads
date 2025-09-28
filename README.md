# Multithreading in Java 🧵

This project demonstrates **Java Multithreading** concepts using:  
- Extending the `Thread` class  
- Implementing the `Runnable` interface  
- Using **lambda expressions** to create threads  
- Solving the **Producer-Consumer problem** with `wait()`, `notify()`, and `notifyAll()`  
- Using `BlockingQueue` for thread-safe producer-consumer implementation  

---

## 📂 Project Structure

```text
P12-THREADS
│
├── src
│   └── org
│       └── StudyEasy
│           ├── Main.java
│           └── SharedBuffer.java
│
├── .gitignore
└── P12-Threads.iml
```

---

## ✨ Features

- **Custom Thread Creation:**
  - `MyThread` extends `Thread`.  
  - `RunnableThread` implements `Runnable`.  
  - Lambda-based thread using inline `Runnable`.  

- **Producer-Consumer Problem (Two Approaches):**
  1. **Using SharedBuffer**  
     - Implements `produce()` and `consume()` methods with synchronized blocks.  
     - Demonstrates usage of `wait()`, `notify()`, and `notifyAll()`.  

  2. **Using BlockingQueue**  
     - Thread-safe implementation with `ArrayBlockingQueue`.  
     - Simplifies producer-consumer synchronization by blocking when the queue is full/empty.  

- **Thread Management:**
  - `start()`, `join()`, `sleep()`, `interrupt()` usage.  

---

## 🛠️ How It Works

### Custom Threads
```java
MyThread thread1 = new MyThread("Thread 1");
thread1.start();

Thread thread2 = new Thread(new RunnableThread());
thread2.setName("Thread 2");
thread2.start();

new Thread(() -> {
    System.out.println("This is an anonymous (Lambda) thread!");
    System.out.println(Thread.currentThread().toString());
}).start();
```

### Producer-Consumer with `SharedBuffer`
```java
SharedBuffer sharedBuffer = new SharedBuffer();
Thread producer = new Thread(() -> {
    try {
        for(int i = 1; i < 10; i++){
            sharedBuffer.produce(i);
            Thread.sleep(100);
        }
    } catch (InterruptedException e) {
        System.out.println("Producer interrupted!");
    }
});
Thread consumer = new Thread(() -> {
    try {
        while(true){
            int consumed = sharedBuffer.consume();
            Thread.sleep(500);
        }
    } catch (InterruptedException e) {
        System.out.println("Consumer interrupted!");
    }
});
producer.start();
consumer.start();
```

### Producer-Consumer with `BlockingQueue`
```java
BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(2);

// Producer
new Thread(() -> {
    try {
        for(int i = 1; i <= 5; i++){
            queue.put(i);
            System.out.println("Produced: " + i);
        }
    } catch (InterruptedException e) {}
}).start();

// Consumer
new Thread(() -> {
    try {
        for(int i = 1; i <= 5; i++){
            int item = queue.take();
            System.out.println("Consumed: " + item);
        }
    } catch (InterruptedException e) {}
}).start();
```

---

## 🚀 Sample Run

```text
This is a custom thread! The current Thread is Thread 1 . Iteration is 1
This is a custom runnable thread! The current Thread is Thread 2 . Iteration is 1
This is an anonymous (Lambda) thread!
Thread[Thread-0,5,main]

Successfully produced element 1
The element consumed is 1
Produced: 1
Consumed: 1
...
```

---

## 🔑 Concepts Covered

- **Thread creation** via extending `Thread` and implementing `Runnable`.  
- **Anonymous/Lambda threads** for concise syntax.  
- **Producer-Consumer synchronization** using `wait()`, `notify()`, `notifyAll()`.  
- **BlockingQueue** as a higher-level concurrency utility.  
- **Thread lifecycle** management with `start()`, `join()`, `sleep()`, and `interrupt()`.  

---

## ▶️ How to Run

```bash
# Compile
javac src/org/StudyEasy/*.java

# Run
java org.StudyEasy.Main
```

---

## 📚 Learning Notes

This project shows practical applications of multithreading in Java:  
- Understanding thread basics.  
- Coordinating producer-consumer workflows.  
- Using both low-level (`wait/notify`) and high-level (`BlockingQueue`) concurrency mechanisms.  

---

## 👨‍💻 Author
Teja Nayani  
