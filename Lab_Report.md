# Inventory Management System Lab Report

## Aim

To design and develop a desktop-based Inventory Management System using Java Swing and JDBC for managing products, stock levels, and suppliers.

## Objective

- To apply object-oriented programming concepts in Java.
- To build a graphical user interface using Swing.
- To connect a Java application with a database using JDBC.
- To perform CRUD operations on products and suppliers.
- To implement stock management, search, low stock alert, and file export features.

## Theory

An Inventory Management System is a software application used to track products, quantities, and supplier details in an organized way. In this project, Java is used as the programming language because it supports object-oriented programming, exception handling, file handling, GUI development, and database connectivity.

Swing is used to create the desktop interface. JDBC is used to connect Java with an SQLite database. The application follows a modular structure:

- `model` package stores data classes such as Product and Supplier.
- `dao` package handles database operations.
- `ui` package contains GUI classes.
- `util` package provides helper features such as validation and file export.
- `service` package contains collection-based inventory logic.

This project demonstrates important concepts such as encapsulation, constructors, collections (`ArrayList`, `HashMap`), exception handling, file handling, and multithreading.

## Procedure

1. Create the Java project structure in VS Code.
2. Create model classes `Product` and `Supplier`.
3. Build `InventoryManager` to practice CRUD operations using collections.
4. Create `DBConnection` and initialize the SQLite database tables.
5. Implement `ProductDAO` and `SupplierDAO` using JDBC and `PreparedStatement`.
6. Design the GUI using Swing components such as `JFrame`, `JButton`, `JLabel`, `JTextField`, and `JTable`.
7. Build product and supplier forms for adding and updating records.
8. Connect GUI actions to DAO methods.
9. Add stock increase/decrease, product search, low stock alert, and CSV export.
10. Test all features and fix errors.

## Output Description

The application opens a main window with two sections:

- A product section that displays all products in a table.
- A supplier section that displays all suppliers in another table.

The main features include:

- Add, update, delete, and view products
- Add, update, delete, and view suppliers
- Increase and decrease stock
- Search products by name
- Display low stock products
- Export product data to CSV file
- Display alerts through the status label for low stock monitoring

## Conclusion

The Inventory Management System was successfully developed using Java Swing and JDBC. The project shows how desktop applications can be built with a user-friendly interface and proper database connectivity. It also demonstrates the use of OOP, collections, exception handling, file handling, and multithreading in a real-world capstone project.
