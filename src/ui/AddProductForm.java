package ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.function.Consumer;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import dao.ProductDAO;
import model.Product;
import util.InputValidator;

public class AddProductForm extends JDialog {
    private final JTextField idField;
    private final JTextField nameField;
    private final JTextField priceField;
    private final JTextField quantityField;
    private final JTextField supplierIdField;

    public AddProductForm(MainFrame parent, Product product, Consumer<Boolean> onSave) {
        super(parent, product == null ? "Add Product" : "Update Product", true);

        idField = new JTextField();
        nameField = new JTextField();
        priceField = new JTextField();
        quantityField = new JTextField();
        supplierIdField = new JTextField();

        if (product != null) {
            idField.setText(String.valueOf(product.getId()));
            idField.setEditable(false);
            nameField.setText(product.getName());
            priceField.setText(String.valueOf(product.getPrice()));
            quantityField.setText(String.valueOf(product.getQuantity()));
            supplierIdField.setText(String.valueOf(product.getSupplierId()));
        }

        setLayout(new BorderLayout(10, 10));
        add(createFormPanel(), BorderLayout.CENTER);
        add(createButtonPanel(product, onSave), BorderLayout.SOUTH);

        setSize(380, 260);
        setLocationRelativeTo(parent);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 8, 8));
        panel.add(new JLabel("Product ID:"));
        panel.add(idField);
        panel.add(new JLabel("Product Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Price:"));
        panel.add(priceField);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);
        panel.add(new JLabel("Supplier ID:"));
        panel.add(supplierIdField);
        return panel;
    }

    private JPanel createButtonPanel(Product existingProduct, Consumer<Boolean> onSave) {
        JPanel panel = new JPanel();
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        saveButton.addActionListener(event -> saveProduct(existingProduct, onSave));
        cancelButton.addActionListener(event -> dispose());

        panel.add(saveButton);
        panel.add(cancelButton);
        return panel;
    }

    private void saveProduct(Product existingProduct, Consumer<Boolean> onSave) {
        try {
            int id = InputValidator.parsePositiveInt(idField.getText(), "Product ID");
            String name = InputValidator.requireText(nameField.getText(), "Product Name");
            double price = InputValidator.parsePositiveDouble(priceField.getText(), "Price");
            int quantity = InputValidator.parsePositiveInt(quantityField.getText(), "Quantity");
            int supplierId = InputValidator.parsePositiveInt(supplierIdField.getText(), "Supplier ID");

            Product product = new Product(id, name, price, quantity, supplierId);
            ProductDAO productDAO = new ProductDAO();

            boolean success;
            if (existingProduct == null) {
                success = productDAO.addProduct(product);
            } else {
                success = productDAO.updateProduct(product);
            }

            if (success) {
                JOptionPane.showMessageDialog(this, "Product saved successfully.");
                onSave.accept(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "No changes were saved.");
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
