# Inventory Management System

Desktop-based Inventory Management System built in Java using Swing for GUI and JDBC with SQLite for data storage.

## Folder Structure

- `src/model` - Product and Supplier classes
- `src/service` - InventoryManager class for collection-based operations
- `src/dao` - JDBC connection and DAO classes
- `src/ui` - Swing GUI screens and forms
- `src/util` - File export and validation helpers
- `src/Main.java` - Application entry point

## SQLite JDBC Driver

You need the SQLite JDBC driver JAR to run database features.

1. Download `sqlite-jdbc` JAR.
2. Place it inside a `lib/` folder.
3. Compile:

```bash
javac -cp "lib/*:src" src/Main.java src/model/*.java src/service/*.java src/dao/*.java src/ui/*.java src/util/*.java
```

4. Run:

```bash
java -cp "lib/*:src" Main
```

## Sample Data

Suppliers:
- `1, Tech Distributors, 9876543210`
- `2, Office Hub, office@example.com`

Products:
- `101, Keyboard, 799.0, 25, 1`
- `102, Mouse, 499.0, 8, 1`
- `103, Notebook Pack, 120.0, 30, 2`
