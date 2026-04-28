package ui;

import dao.SupplierDAO;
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
import model.Supplier;
import util.InputValidator;

public class AddSupplierForm extends JDialog {
    private final JTextField idField;
    private final JTextField nameField;
    private final JTextField contactField;

    public AddSupplierForm(MainFrame parent, Supplier supplier, Consumer<Boolean> onSave) {
        super(parent, supplier == null ? "Add Supplier" : "Update Supplier", true);

        idField = new JTextField();
        nameField = new JTextField();
        contactField = new JTextField();

        if (supplier != null) {
            idField.setText(String.valueOf(supplier.getId()));
            idField.setEditable(false);
            nameField.setText(supplier.getName());
            contactField.setText(supplier.getContact());
        }

        setLayout(new BorderLayout(10, 10));
        add(createFormPanel(), BorderLayout.CENTER);
        add(createButtonPanel(supplier, onSave), BorderLayout.SOUTH);

        setSize(350, 200);
        setLocationRelativeTo(parent);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 8, 8));
        panel.add(new JLabel("Supplier ID:"));
        panel.add(idField);
        panel.add(new JLabel("Supplier Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Contact:"));
        panel.add(contactField);
        return panel;
    }

    private JPanel createButtonPanel(Supplier existingSupplier, Consumer<Boolean> onSave) {
        JPanel panel = new JPanel();
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        saveButton.addActionListener(event -> saveSupplier(existingSupplier, onSave));
        cancelButton.addActionListener(event -> dispose());

        panel.add(saveButton);
        panel.add(cancelButton);
        return panel;
    }

    private void saveSupplier(Supplier existingSupplier, Consumer<Boolean> onSave) {
        try {
            int id = InputValidator.parsePositiveInt(idField.getText(), "Supplier ID");
            String name = InputValidator.requireText(nameField.getText(), "Supplier Name");
            String contact = InputValidator.requireText(contactField.getText(), "Contact");

            Supplier supplier = new Supplier(id, name, contact);
            SupplierDAO supplierDAO = new SupplierDAO();

            boolean success;
            if (existingSupplier == null) {
                success = supplierDAO.addSupplier(supplier);
            } else {
                success = supplierDAO.updateSupplier(supplier);
            }

            if (success) {
                JOptionPane.showMessageDialog(this, "Supplier saved successfully.");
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