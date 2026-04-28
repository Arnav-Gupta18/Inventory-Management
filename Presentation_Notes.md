# Inventory Management System Presentation Notes

## Title

Inventory Management System using Java Swing and JDBC

## 1. Introduction

This project is a desktop-based Inventory Management System developed in Java. It helps manage products, stock levels, and supplier details using a graphical user interface. The application is built using Java Swing for the front end and JDBC with SQLite for the back end.

The main goal of the project is to simplify inventory operations such as adding new products, updating stock, managing supplier information, searching for records, and exporting data.

## 2. Technologies Used

- Programming Language: Java
- GUI Framework: Swing
- Database Connectivity: JDBC
- Database Used: SQLite
- IDE: VS Code
- Platform: Mac

## 3. Main Concepts Used

### A. Object-Oriented Programming

The project is based on OOP principles.

- `Product` class represents each product in the inventory.
- `Supplier` class represents supplier details.
- `InventoryManager` manages product and supplier data in memory.

Important OOP features used:

- Classes and Objects
- Constructors
- Encapsulation using private fields and public getters/setters
- Modular design using packages

### B. Collections Framework

The project uses Java Collections for in-memory management.

- `ArrayList<Product>` is used to store products.
- `HashMap<Integer, Supplier>` is used to store suppliers.

This helps demonstrate collection-based CRUD operations before and alongside database operations.

### C. Exception Handling

Exception handling is used to make the application safe and user-friendly.

- Invalid numeric input is handled.
- Empty fields are prevented.
- Negative stock is not allowed.
- Database errors are caught and shown using dialog messages.

### D. File Handling

The project supports exporting inventory data into a CSV file.

- `FileWriter` and `BufferedWriter` are used.
- This feature is useful for reports and backup.

### E. GUI Programming with Swing

Java Swing is used to create the complete desktop application interface.

GUI components used:

- `JFrame`
- `JDialog`
- `JButton`
- `JLabel`
- `JTextField`
- `JTable`
- `JScrollPane`
- `JOptionPane`

### F. JDBC

JDBC is used to connect Java to the SQLite database.

Main JDBC elements used:

- `Connection`
- `PreparedStatement`
- `ResultSet`
- SQL queries for insert, update, delete, and select

Prepared statements are used because they are safer and better for handling input values.

### G. Database Design

The application uses two tables:

#### Products Table

- `id`
- `name`
- `price`
- `quantity`
- `supplier_id`

#### Suppliers Table

- `id`
- `name`
- `contact`

The `supplier_id` in the products table connects each product to a supplier.

### H. Multithreading

A background thread checks whether any products have low stock.

- If quantity is less than 10, the status bar gives a warning.
- This runs without freezing the GUI.

## 4. Project Structure

- `src/model`
  - `Product.java`
  - `Supplier.java`
- `src/service`
  - `InventoryManager.java`
- `src/dao`
  - `DBConnection.java`
  - `ProductDAO.java`
  - `SupplierDAO.java`
- `src/ui`
  - `MainFrame.java`
  - `AddProductForm.java`
  - `AddSupplierForm.java`
- `src/util`
  - `InputValidator.java`
  - `FileHandler.java`
- `src/Main.java`

## 5. How the Project Works

### Step 1: Application Starts

The program starts from `Main.java`.

- It sets the look and feel of the Swing interface.
- It initializes the SQLite database.
- It opens the main application window.

### Step 2: Database Initialization

`DBConnection.java` creates the database connection and creates the required tables if they do not already exist.

This means the application can prepare its database automatically when it runs.

### Step 3: Main Window Opens

The `MainFrame` class creates the main interface.

It contains:

- Product table
- Supplier table
- Search box
- Buttons for add, update, delete, stock management, low stock, and export

### Step 4: Product and Supplier Management

When the user clicks add or update:

- A form opens in a dialog box.
- Input is taken from text fields.
- Input is validated.
- DAO classes save the data in the database.

### Step 5: CRUD Operations

The application supports:

- Add Product
- Update Product
- Delete Product
- View Products
- Add Supplier
- Update Supplier
- Delete Supplier
- View Suppliers

These operations are handled by:

- `ProductDAO`
- `SupplierDAO`

### Step 6: Stock Management

The user can:

- Increase stock
- Decrease stock

The stock update is validated so quantity never becomes negative.

### Step 7: Search and Filter

The search feature allows users to find products by name.

- The GUI sends the search text to `ProductDAO`
- The DAO runs a SQL query using `LIKE`
- Matching products are shown in the table

### Step 8: Low Stock Alert

The system checks products with quantity below 10.

- The user can press the `Low Stock` button to filter those products
- A background thread also keeps monitoring low stock and updates the status label

### Step 9: Export to CSV

When the user clicks `Export CSV`:

- Product data is read from the database
- The system creates a CSV file
- The file can be used for reporting or backup

## 6. Features Implemented

- Add Product
- Update Product
- Delete Product
- View Products
- Search Product
- Increase Stock
- Decrease Stock
- Low Stock Alert
- Add Supplier
- Update Supplier
- Delete Supplier
- View Suppliers
- Export Inventory to CSV

## 7. Why SQLite Was Used

SQLite was selected because:

- It is lightweight
- It does not require separate server installation
- It is easy for desktop applications
- It is beginner-friendly for academic projects

The database used in this project is SQLite, not PostgreSQL or MySQL.

## 8. Important Classes Explanation

### `Product.java`

Stores all product-related fields and methods.

### `Supplier.java`

Stores supplier details.

### `InventoryManager.java`

Demonstrates use of collections like `ArrayList` and `HashMap`.

### `DBConnection.java`

Creates the SQLite connection and initializes tables.

### `ProductDAO.java`

Handles all product database operations such as add, update, delete, search, and stock update.

### `SupplierDAO.java`

Handles supplier database operations.

### `InputValidator.java`

Checks user input before saving it.

### `FileHandler.java`

Exports product data to CSV.

### `MainFrame.java`

Acts as the main GUI dashboard.

### `AddProductForm.java` and `AddSupplierForm.java`

Provide forms for input and update operations.

## 9. Advantages of the Project

- Easy-to-use GUI
- Supports real database storage
- Prevents invalid input
- Useful for small shops or inventory labs
- Demonstrates multiple Java concepts in one project

## 10. Limitations

- No login system added yet
- Basic UI design
- Single-user desktop use
- No advanced reporting dashboard

## 11. Future Improvements

- Add login authentication
- Add category management
- Add sales and billing module
- Add charts and reports
- Add supplier-product relationship validation

## 12. Conclusion

This Inventory Management System successfully demonstrates how Java can be used to build a complete desktop application using Swing and JDBC. It combines OOP, collections, exception handling, file handling, GUI, database operations, and multithreading in one practical capstone project.

It is a beginner-friendly but complete project that is suitable for presentation, viva, and lab submission.

## 13. Short Presentation Script

Good morning sir/ma'am. My project title is Inventory Management System using Java Swing and JDBC.

This is a desktop-based application developed in Java to manage products, stock, and suppliers. I used Swing to build the graphical user interface and JDBC with SQLite to connect the application to the database.

The project includes features like adding, updating, deleting, and viewing products, stock management, supplier management, search, low stock alert, and CSV export.

In this project I used important Java concepts such as object-oriented programming, encapsulation, collections framework, exception handling, file handling, multithreading, Swing GUI components, and JDBC.

The application starts from Main.java, initializes the database, and opens the main dashboard. From the dashboard, the user can manage products and suppliers using forms and buttons. All data is stored in SQLite tables using DAO classes and prepared statements.

This project helped me understand how to build a complete Java desktop application with both frontend and backend integration.

Thank you.
