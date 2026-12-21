# oopsj-microproject-31

Micro project on Overloaded Display Method

# Overloaded Display Method

## OOP with Java – Micro-Project

**Course Code:** 1BCS302
**Project Title:** Overloaded Display Method
**Difficulty Level:** Easy

---

## 1. Team Details

| Name                          | USN        | GitHub Username        |
| ----------------------------- | ---------- | ---------------------- |
| Vinay Basavaraj Doddanagoudra | 2BL25CS173 | vinaydoddanagoudra-hue |

---

## 2. Problem Statement

The objective of this project is to develop a Java application that demonstrates the concept of Method Overloading and Compile-Time Polymorphism.

The program uses the same method name `display()` with different parameter types such as int, double, String, and Object.

The program performs the following operations:

1. Displays an integer value using the display() method.
2. Displays a double value using the display() method.
3. Displays a string using the display() method.
4. Displays an object using the display() method.
5. Demonstrates type promotion in Java.

The compiler automatically selects the appropriate overloaded method based on the argument type during compilation.

---

## 3. Objectives

- To understand the concept of method overloading in Java.
- To use the same method name with different parameters.
- To understand compile-time polymorphism.
- To demonstrate type promotion in Java.
- To understand how Java selects the appropriate overloaded method.
- To develop a simple Java application.

---

## 4. Concepts Used

| Concept                   | Description                                                            | Implemented In    |
| ------------------------- | ---------------------------------------------------------------------- | ----------------- |
| Method Overloading        | Defining multiple methods with the same name but different parameters. | DisplayDemo.java  |
| Compile-Time Polymorphism | The compiler selects the appropriate method during compilation.        | display() methods |
| Type Promotion            | Converting a smaller data type into a compatible larger data type.     | Method calls      |
| Inheritance               | Integer class is a subclass of Object.                                 | display(Object a) |
| Methods                   | Separates different display operations into reusable methods.          | DisplayDemo.java  |
| Class and Objects         | Organizes the application using a Java class.                          | DisplayDemo.java  |

---

## 5. Project Structure

```text
Overloaded-Display-Method/
│
├── README.md
│
├── src/
│   └── DisplayDemo.java
│
├── output.txt
│
└── .gitignore
```

---

## 6. Description of Java Files

### DisplayDemo.java

This is the main Java class of the project.

Responsibilities:

- Defines four overloaded methods named display().
- Displays integer values.
- Displays double values.
- Displays string values.
- Displays object values.
- Demonstrates type promotion and method selection.

### Overloaded Methods

- `display(int a)` – Displays an integer value.
- `display(double a)` – Displays a double value.
- `display(String a)` – Displays a string value.
- `display(Object a)` – Displays an object value.

---

## 7. How to Compile and Run

### Requirements

- Java Development Kit (JDK 8 or higher).
- Visual Studio Code or any Java-supported IDE.
- Windows PowerShell or Command Prompt.

### Step 1: Open the project folder

Open the terminal inside the main project directory.

### Step 2: Navigate to the src folder

```powershell
cd src
```

### Step 3: Compile the Java file

```powershell
javac DisplayDemo.java
```

### Step 4: Execute the program

```powershell
java DisplayDemo
```

---

## 8. Sample Input and Expected Output

### Test Case 1: Integer Value

**Input:** 10

**Expected Output:**

```text
Integer value: 10
```

### Test Case 2: Double Value

**Input:** 25.5

**Expected Output:**

```text
Double value: 25.5
```

### Test Case 3: String Value

**Input:** Hello Java

**Expected Output:**

```text
String value: Hello Java
```

### Test Case 4: Object Value

**Input:** 100

**Expected Output:**

```text
Object value: 100
```

### Test Case 5: Type Promotion

**Expected Output:**

```text
Double value: 10.5
Integer value: 65
```

---

## 9. Features of the Project

- Demonstrates method overloading using the same method name.
- Uses different parameter types.
- Demonstrates compile-time polymorphism.
- Shows type promotion in Java.
- Explains how the compiler selects overloaded methods.
- Uses simple and reusable methods.

---

## 10. Conclusion

The Overloaded Display Method project demonstrates the concept of method overloading in Java.

Through this project, we learned how to define multiple methods with the same name but different parameters. We also understood compile-time polymorphism, type promotion, and how Java selects the appropriate overloaded method.

This project improved our understanding of Java methods and object-oriented programming concepts.

---

**Project:** Overloaded Display Method
**Course:** OOP with Java (1BCS302)
