/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Models.Customer;
import MysqlConnection.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author HP
 */
public class CustomerService {
        public ResultSet getAllCustomers() throws SQLException {

        String sql = """
                SELECT
                    customer_id,
                    first_name,
                    last_name,
                    nic_passport,
                    email,
                    phone,
                    address,
                    nationality,
                    created_at
                FROM customers
                ORDER BY customer_id DESC
                """;

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        return statement.executeQuery();
    }
        
        public Customer getCustomerById(int customerId) {

    String sql = """
            SELECT
                customer_id,
                first_name,
                last_name,
                nic_passport,
                email,
                phone,
                address,
                nationality
            FROM customers
            WHERE customer_id = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(1, customerId);

        ResultSet resultSet =
                statement.executeQuery();

        if (resultSet.next()) {

            Customer customer = new Customer();

            customer.setCustomerId(
                    resultSet.getInt("customer_id")
            );

            customer.setFirstName(
                    resultSet.getString("first_name")
            );

            customer.setLastName(
                    resultSet.getString("last_name")
            );

            customer.setNicPassport(
                    resultSet.getString("nic_passport")
            );

            customer.setEmail(
                    resultSet.getString("email")
            );

            customer.setPhone(
                    resultSet.getString("phone")
            );

            customer.setAddress(
                    resultSet.getString("address")
            );

            customer.setNationality(
                    resultSet.getString("nationality")
            );

            return customer;
        }

    } catch (SQLException e) {

        System.err.println(
                "Customer Search Error: "
                + e.getMessage()
        );
    }

    return null;
}
        
  public boolean updateCustomer(Customer customer) {

    String sql = """
            UPDATE customers
            SET first_name = ?,
                last_name = ?,
                nic_passport = ?,
                email = ?,
                phone = ?,
                address = ?,
                nationality = ?
            WHERE customer_id = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(1, customer.getFirstName());
        statement.setString(2, customer.getLastName());
        statement.setString(3, customer.getNicPassport());
        statement.setString(4, customer.getEmail());
        statement.setString(5, customer.getPhone());
        statement.setString(6, customer.getAddress());
        statement.setString(7, customer.getNationality());
        statement.setInt(8, customer.getCustomerId());

        int rowsUpdated = statement.executeUpdate();

        return rowsUpdated > 0;

    } catch (SQLException e) {

        System.err.println(
                "Customer Update Error: "
                + e.getMessage()
        );

        return false;
    }
}
  public boolean deleteCustomer(int customerId) {

    String sql = """
            DELETE FROM customers
            WHERE customer_id = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(1, customerId);

        int rowsDeleted = statement.executeUpdate();

        return rowsDeleted > 0;

    } catch (SQLException e) {

        System.err.println(
                "Customer Delete Error: "
                + e.getMessage()
        );

        return false;
    }
}
  
  public boolean addCustomer(Customer customer) {

    String sql = """
            INSERT INTO customers (
                first_name,
                last_name,
                nic_passport,
                email,
                phone,
                address,
                nationality
            )
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(1, customer.getFirstName());
        statement.setString(2, customer.getLastName());
        statement.setString(3, customer.getNicPassport());
        statement.setString(4, customer.getEmail());
        statement.setString(5, customer.getPhone());
        statement.setString(6, customer.getAddress());
        statement.setString(7, customer.getNationality());

        int rowsInserted = statement.executeUpdate();

        return rowsInserted > 0;

    } catch (SQLException e) {

        System.err.println(
                "Customer Add Error: "
                + e.getMessage()
        );

        return false;
    }
}
  
  
  
}

