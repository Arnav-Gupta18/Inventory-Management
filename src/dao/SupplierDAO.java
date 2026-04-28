package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Supplier;

public class SupplierDAO {
    public boolean addSupplier(Supplier supplier) throws SQLException {
        String sql = "INSERT INTO suppliers(id, name, contact) VALUES(?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, supplier.getId());
            preparedStatement.setString(2, supplier.getName());
            preparedStatement.setString(3, supplier.getContact());
            return preparedStatement.executeUpdate() > 0;
        }
    }

    public boolean updateSupplier(Supplier supplier) throws SQLException {
        String sql = "UPDATE suppliers SET name = ?, contact = ? WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, supplier.getName());
            preparedStatement.setString(2, supplier.getContact());
            preparedStatement.setInt(3, supplier.getId());
            return preparedStatement.executeUpdate() > 0;
        }
    }

    public boolean deleteSupplier(int supplierId) throws SQLException {
        String sql = "DELETE FROM suppliers WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, supplierId);
            return preparedStatement.executeUpdate() > 0;
        }
    }

    public Supplier getSupplierById(int supplierId) throws SQLException {
        String sql = "SELECT * FROM suppliers WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, supplierId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return mapRow(resultSet);
                }
            }
        }
        return null;
    }

    public List<Supplier> getAllSuppliers() throws SQLException {
        String sql = "SELECT * FROM suppliers ORDER BY id";
        List<Supplier> suppliers = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                suppliers.add(mapRow(resultSet));
            }
        }
        return suppliers;
    }

    private Supplier mapRow(ResultSet resultSet) throws SQLException {
        return new Supplier(
                resultSet.getInt("id"),
                resultSet.getString("name"),
                resultSet.getString("contact"));
    }
}
