# Inventory Manager

A Java console application that manages a product catalog and tracks stock levels in memory.

## Features

- Add one or more products (ID, name, price, stock quantity)
- List all products
- Increase or decrease a product's stock
- Rejects duplicate IDs, negative prices or stock, and removing more than is available

## Project Structure

| File             | Purpose                           |
| ---------------- | --------------------------------- |
| `Product.java`   | Product details and stock changes |
| `Inventory.java` | Stores, finds and lists products  |
| `Main.java`      | Menu and user input               |

## Requirements

Java Development Kit (JDK) 17 or later

## How to Compile and Run

```
javac *.java
java Main
```

## Menu

```
1) Add product
2) List products
3) Increase stock
4) Decrease stock
5) Exit
```

## Limitations

- Data is lost when the program exits
- Entering text where a number is expected stops the program

## Concepts Used

Classes and objects, `ArrayList`, loops, conditionals and `Scanner`
