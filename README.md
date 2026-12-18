# Overloaded Display Method

## 1. About the Project
The Overloaded Display Method is a Java mini project that demonstrates the concept of **Method Overloading** and **Compile-Time Polymorphism**.

In this program, the same method name `display()` is used with different parameter types such as `int`, `double`, `String`, and `Object`.

## 2. Objectives
- To understand the concept of method overloading.
- To use the same method name with different parameters.
- To understand compile-time polymorphism.
- To demonstrate type promotion in Java.
- To understand how Java selects the appropriate overloaded method.

## 3. Technologies Used
- Programming Language: Java
- Software: Visual Studio Code
- JDK: Java Development Kit (JDK 8 or higher)

## 4. Concepts Used
1. **Method Overloading:** Defining multiple methods with the same name but different parameters.
2. **Compile-Time Polymorphism:** The compiler selects the appropriate method during compilation.
3. **Type Promotion:** Converting a smaller data type into a compatible larger data type.
4. **Inheritance Relationship:** The Integer class is a subclass of Object.

## 5. Project Structure

```text
Overloaded-Display-Method/
│
├── src/
│   └── DisplayDemo.java
│
├── output.txt
├── README.md
└── .gitignore
```

## 6. Program Description

The program defines four overloaded methods named `display()`:

- `display(int a)` – Displays an integer value.
- `display(double a)` – Displays a double value.
- `display(String a)` – Displays a string value.
- `display(Object a)` – Displays an object value.

The main method calls these methods using different types of arguments to demonstrate method overloading.

## 7. How to Run the Program

1. Install Java JDK.
2. Open the project folder in Visual Studio Code.
3. Open the terminal.
4. Navigate to the src folder.

```bash
cd src
```

5. Compile the Java program.

```bash
javac DisplayDemo.java
```

6. Execute the program.

```bash
java DisplayDemo
```

## 8. Output

```text
Integer value: 10
Double value: 25.5
String value: Hello Java
Object value: 100
Double value: 10.5
Integer value: 65
```

## 9. Result

The program was executed successfully and demonstrated method overloading in Java. It showed how the compiler selects the appropriate method based on the argument type.

## 10. Conclusion

This project helps us understand method overloading and compile-time polymorphism in Java. It also demonstrates type promotion and method selection based on different argument types.

## 11. Author

**Name:** Vinay Basavaraj Doddanagoudra  
**USN:** 2BL25CS173  
**Department:** Computer Science and Engineering  
**College:** BLDEA's V.P. Dr. P.G. Halakatti College of Engineering and Technology, Vijayapur