package service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Product;
import model.Supplier;

public class InventoryManager {
    private final List<Product> products;
    private final Map<Integer, Supplier> suppliers;

    public InventoryManager() {
        this.products = new ArrayList<>();
        this.suppliers = new HashMap<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void updateProduct(Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == updatedProduct.getId()) {
                products.set(i, updatedProduct);
                return;
            }
        }
    }

    public void deleteProduct(int productId) {
        products.removeIf(product -> product.getId() == productId);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public void clearProducts() {
        products.clear();
    }

    public Product findProductById(int productId) {
        for (Product product : products) {
            if (product.getId() == productId) {
                return product;
            }
        }
        return null;
    }

    public List<Product> searchProducts(String keyword) {
        List<Product> matches = new ArrayList<>();
        String searchTerm = keyword == null ? "" : keyword.toLowerCase();

        for (Product product : products) {
            if (product.getName().toLowerCase().contains(searchTerm)) {
                matches.add(product);
            }
        }
        return matches;
    }

    public List<Product> getLowStockProducts(int threshold) {
        List<Product> lowStockProducts = new ArrayList<>();

        for (Product product : products) {
            if (product.getQuantity() < threshold) {
                lowStockProducts.add(product);
            }
        }
        return lowStockProducts;
    }

    public void addSupplier(Supplier supplier) {
        suppliers.put(supplier.getId(), supplier);
    }

    public Supplier getSupplier(int supplierId) {
        return suppliers.get(supplierId);
    }

    public List<Supplier> getAllSuppliers() {
        return new ArrayList<>(suppliers.values());
    }

    public void clearSuppliers() {
        suppliers.clear();
    }
}
