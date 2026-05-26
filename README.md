# Library Management MVP

## Description
A simple Java console-based library management system demonstrating OOP concepts.

## How to Run

Compile:

```bash
javac *.java
```

Run:

```bash
java Main
```

---

## OOP Concepts Demonstrated

### 1. Classes and Objects
- Files: LibraryItem.java, Book.java, Magazine.java
- Object creation: Main.java lines 8–18

### 2. Encapsulation
- Private fields + getters/setters
- File: LibraryItem.java lines 3–28

### 3. Inheritance
- Book and Magazine extend LibraryItem
- Files:
  - Book.java
  - Magazine.java

### 4. Polymorphism

**Runtime Polymorphism**
- Overridden `displayInfo()`

**Compile-Time Polymorphism**
- Overloaded `displayInfo(boolean detailed)`

**Superclass Reference**
```java
LibraryItem b1 = new Book(...);
```
