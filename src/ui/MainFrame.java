package ui;

import dao.ProductDAO;
import dao.SupplierDAO;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import model.Product;
import model.Supplier;
import service.InventoryManager;
import util.FileHandler;
import util.InputValidator;

public class MainFrame extends JFrame {
    private final ProductDAO productDAO;
    private final SupplierDAO supplierDAO;
    private final InventoryManager inventoryManager;

    private final DefaultTableModel productTableModel;
    private final DefaultTableModel supplierTableModel;
    private final JTable productTable;
    private final JTable supplierTable;
    private final JTextField searchField;
    private final JLabel statusLabel;

    public MainFrame() {
        productDAO = new ProductDAO();
        supplierDAO = new SupplierDAO();
        inventoryManager = new InventoryManager();

        productTableModel = new DefaultTableModel(
                new String[] { "ID", "Name", "Price", "Quantity", "Supplier ID" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        supplierTableModel = new DefaultTableModel(
                new String[] { "ID", "Name", "Contact" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        productTable = new JTable(productTableModel);
        supplierTable = new JTable(supplierTableModel);
        searchField = new JTextField(18);
        statusLabel = new JLabel("Welcome to Inventory Management System");

        setTitle("Inventory Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setMinimumSize(new Dimension(900, 550));
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));
        ((JPanel) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        add(createTopPanel(), BorderLayout.NORTH);
        add(createCenterPanel(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);

        refreshAllTables();
        startLowStockMonitor();
    }

    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Inventory Management System", SwingConstants.CENTER);
        titleLabel.setFont(titleLabel.getFont().deriveFont(20f));
        panel.add(titleLabel, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton searchButton = new JButton("Search");
        JButton viewAllButton = new JButton("View All");
        JButton exportButton = new JButton("Export CSV");

        searchButton.addActionListener(event -> searchProducts());
        viewAllButton.addActionListener(event -> loadProducts());
        exportButton.addActionListener(event -> exportProducts());

        searchPanel.add(new JLabel("Search Product:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(viewAllButton);
        searchPanel.add(exportButton);

        panel.add(searchPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JSplitPane createCenterPanel() {
        JPanel productPanel = new JPanel(new BorderLayout(10, 10));
        productPanel.add(new JLabel("Products"), BorderLayout.NORTH);
        productPanel.add(new JScrollPane(productTable), BorderLayout.CENTER);
        productPanel.add(createProductButtonPanel(), BorderLayout.SOUTH);

        JPanel supplierPanel = new JPanel(new BorderLayout(10, 10));
        supplierPanel.add(new JLabel("Suppliers"), BorderLayout.NORTH);
        supplierPanel.add(new JScrollPane(supplierTable), BorderLayout.CENTER);
        supplierPanel.add(createSupplierButtonPanel(), BorderLayout.SOUTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, productPanel, supplierPanel);
        splitPane.setResizeWeight(0.65);
        return splitPane;
    }

    private JPanel createProductButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 3, 8, 8));

        JButton addButton = new JButton("Add Product");
        JButton updateButton = new JButton("Update Product");
        JButton deleteButton = new JButton("Delete Product");
        JButton increaseStockButton = new JButton("Increase Stock");
        JButton decreaseStockButton = new JButton("Decrease Stock");
        JButton lowStockButton = new JButton("Low Stock");

        addButton.addActionListener(event -> openAddProductForm(null));
        updateButton.addActionListener(event -> updateSelectedProduct());
        deleteButton.addActionListener(event -> deleteSelectedProduct());
        increaseStockButton.addActionListener(event -> changeStock(true));
        decreaseStockButton.addActionListener(event -> changeStock(false));
        lowStockButton.addActionListener(event -> showLowStockProducts());

        panel.add(addButton);
        panel.add(updateButton);
        panel.add(deleteButton);
        panel.add(increaseStockButton);
        panel.add(decreaseStockButton);
        panel.add(lowStockButton);
        return panel;
    }

    private JPanel createSupplierButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 8, 8));

        JButton addButton = new JButton("Add Supplier");
        JButton updateButton = new JButton("Update Supplier");
        JButton deleteButton = new JButton("Delete Supplier");

        addButton.addActionListener(event -> openAddSupplierForm(null));
        updateButton.addActionListener(event -> updateSelectedSupplier());
        deleteButton.addActionListener(event -> deleteSelectedSupplier());

        panel.add(addButton);
        panel.add(updateButton);
        panel.add(deleteButton);
        return panel;
    }

    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.add(statusLabel);
        return panel;
    }

    private void openAddProductForm(Product product) {
        AddProductForm form = new AddProductForm(this, product, saved -> refreshAllTables());
        form.setVisible(true);
    }

    private void openAddSupplierForm(Supplier supplier) {
        AddSupplierForm form = new AddSupplierForm(this, supplier, saved -> refreshAllTables());
        form.setVisible(true);
    }

    private void updateSelectedProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select a product first.");
            return;
        }

        int productId = (int) productTableModel.getValueAt(selectedRow, 0);
        try {
            Product product = productDAO.getProductById(productId);
            if (product != null) {
                openAddProductForm(product);
            }
        } catch (SQLException e) {
            showError("Unable to fetch product: " + e.getMessage());
        }
    }

    private void deleteSelectedProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select a product to delete.");
            return;
        }

        int productId = (int) productTableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Delete selected product?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                productDAO.deleteProduct(productId);
                refreshAllTables();
                showMessage("Product deleted successfully.");
            } catch (SQLException e) {
                showError("Unable to delete product: " + e.getMessage());
            }
        }
    }

    private void updateSelectedSupplier() {
        int selectedRow = supplierTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select a supplier first.");
            return;
        }

        int supplierId = (int) supplierTableModel.getValueAt(selectedRow, 0);
        try {
            Supplier supplier = supplierDAO.getSupplierById(supplierId);
            if (supplier != null) {
                openAddSupplierForm(supplier);
            }
        } catch (SQLException e) {
            showError("Unable to fetch supplier: " + e.getMessage());
        }
    }

    private void deleteSelectedSupplier() {
        int selectedRow = supplierTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select a supplier to delete.");
            return;
        }

        int supplierId = (int) supplierTableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Delete selected supplier?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                supplierDAO.deleteSupplier(supplierId);
                refreshAllTables();
                showMessage("Supplier deleted successfully.");
            } catch (SQLException e) {
                showError("Unable to delete supplier: " + e.getMessage());
            }
        }
    }

    private void changeStock(boolean increase) {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select a product to manage stock.");
            return;
        }

        String input = JOptionPane.showInputDialog(this, increase ? "Enter quantity to add:" : "Enter quantity to remove:");
        if (input == null) {
            return;
        }

        try {
            int amount = InputValidator.parsePositiveInt(input, "Stock amount");
            int productId = (int) productTableModel.getValueAt(selectedRow, 0);
            int changeAmount = increase ? amount : -amount;
            boolean success = productDAO.updateStock(productId, changeAmount);

            if (success) {
                refreshAllTables();
                showMessage("Stock updated successfully.");
            } else {
                showMessage("Stock update failed.");
            }
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        } catch (SQLException e) {
            showError("Unable to update stock: " + e.getMessage());
        }
    }

    private void searchProducts() {
        String keyword = searchField.getText().trim();

        try {
            List<Product> products = keyword.isEmpty() ? productDAO.getAllProducts() : productDAO.searchProducts(keyword);
            setProductTableData(products);
            statusLabel.setText(products.size() + " product(s) shown");
        } catch (SQLException e) {
            showError("Search failed: " + e.getMessage());
        }
    }

    private void showLowStockProducts() {
        try {
            List<Product> lowStockProducts = productDAO.getLowStockProducts(10);
            setProductTableData(lowStockProducts);
            statusLabel.setText("Low stock items found: " + lowStockProducts.size());
        } catch (SQLException e) {
            showError("Could not load low stock products: " + e.getMessage());
        }
    }

    private void exportProducts() {
        try {
            List<Product> products = productDAO.getAllProducts();
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setSelectedFile(new java.io.File("inventory_export.csv"));

            int option = fileChooser.showSaveDialog(this);
            if (option == JFileChooser.APPROVE_OPTION) {
                FileHandler.exportProductsToCsv(products, fileChooser.getSelectedFile().getAbsolutePath());
                showMessage("Inventory exported successfully.");
            }
        } catch (SQLException e) {
            showError("Could not fetch products for export: " + e.getMessage());
        } catch (IOException e) {
            showError("Could not write export file: " + e.getMessage());
        }
    }

    private void refreshAllTables() {
        loadProducts();
        loadSuppliers();
    }

    private void loadProducts() {
        try {
            List<Product> products = productDAO.getAllProducts();
            syncInventoryManagerProducts(products);
            setProductTableData(products);
            statusLabel.setText("Loaded " + products.size() + " product(s)");
        } catch (SQLException e) {
            showError("Unable to load products: " + e.getMessage());
        }
    }

    private void loadSuppliers() {
        try {
            List<Supplier> suppliers = supplierDAO.getAllSuppliers();
            syncInventoryManagerSuppliers(suppliers);
            setSupplierTableData(suppliers);
        } catch (SQLException e) {
            showError("Unable to load suppliers: " + e.getMessage());
        }
    }

    private void setProductTableData(List<Product> products) {
        productTableModel.setRowCount(0);
        for (Product product : products) {
            productTableModel.addRow(new Object[] {
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    product.getQuantity(),
                    product.getSupplierId()
            });
        }
    }

    private void setSupplierTableData(List<Supplier> suppliers) {
        supplierTableModel.setRowCount(0);
        for (Supplier supplier : suppliers) {
            supplierTableModel.addRow(new Object[] {
                    supplier.getId(),
                    supplier.getName(),
                    supplier.getContact()
            });
        }
    }

    private void syncInventoryManagerProducts(List<Product> products) {
        inventoryManager.clearProducts();
        for (Product product : products) {
            inventoryManager.addProduct(product);
        }
    }

    private void syncInventoryManagerSuppliers(List<Supplier> suppliers) {
        inventoryManager.clearSuppliers();
        for (Supplier supplier : suppliers) {
            inventoryManager.addSupplier(supplier);
        }
    }

    private void startLowStockMonitor() {
        Thread monitorThread = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    List<Product> lowStockProducts = productDAO.getLowStockProducts(10);
                    SwingUtilities.invokeLater(() -> {
                        if (lowStockProducts.isEmpty()) {
                            statusLabel.setText("All products are above low stock level.");
                        } else {
                            statusLabel.setText("Alert: " + lowStockProducts.size() + " product(s) are below stock level 10.");
                        }
                    });
                    Thread.sleep(15000);
                } catch (SQLException e) {
                    SwingUtilities.invokeLater(() -> statusLabel.setText("Low stock monitor error: " + e.getMessage()));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        monitorThread.setDaemon(true);
        monitorThread.start();
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}