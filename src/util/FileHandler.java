package util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import model.Product;

public class FileHandler {
    private FileHandler() {
    }

    public static void exportProductsToCsv(List<Product> products, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write("ID,Name,Price,Quantity,Supplier ID");
            writer.newLine();

            for (Product product : products) {
                writer.write(product.getId() + ","
                        + escapeCsv(product.getName()) + ","
                        + product.getPrice() + ","
                        + product.getQuantity() + ","
                        + product.getSupplierId());
                writer.newLine();
            }
        }
    }

    private static String escapeCsv(String value) {
        if (value.contains(",") || value.contains("\"")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}
