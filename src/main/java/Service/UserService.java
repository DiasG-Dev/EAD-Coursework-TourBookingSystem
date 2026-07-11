/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;
import Models.User;
import MysqlConnection.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author HP
 */
public class UserService {
    
     public boolean addUser(User user) {

        String sql = """
                INSERT INTO users (
                    role_id,
                    full_name,
                    username,
                    password,
                    email,
                    status
                )
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try {

            Connection connection = DatabaseConnection
                    .getInstance()
                    .getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, user.getRoleId());
            statement.setString(2, user.getFullName());
            statement.setString(3, user.getUsername());
            statement.setString(4, user.getPassword());
            statement.setString(5, user.getEmail());
            statement.setString(6, user.getStatus());

            int rowsInserted = statement.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {

            System.err.println(
                    "User Add Error: " + e.getMessage()
            );

            return false;
        }
    }
     
     public User getUserByUsername(String username) {

    String sql = """
            SELECT
                u.user_id,
                u.role_id,
                u.full_name,
                u.username,
                u.password,
                u.email,
                u.status
            FROM users u
            WHERE u.username = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(1, username);

        ResultSet resultSet =
                statement.executeQuery();

        if (resultSet.next()) {

            User user = new User();

            user.setUserId(
                    resultSet.getInt("user_id")
            );

            user.setRoleId(
                    resultSet.getInt("role_id")
            );

            user.setFullName(
                    resultSet.getString("full_name")
            );

            user.setUsername(
                    resultSet.getString("username")
            );

            user.setPassword(
                    resultSet.getString("password")
            );

            user.setEmail(
                    resultSet.getString("email")
            );

            user.setStatus(
                    resultSet.getString("status")
            );

            return user;
        }

    } catch (SQLException e) {

        System.err.println(
                "User Search Error: " + e.getMessage()
        );
    }

    return null;
}
     
     public boolean updateUser(User user) {

    String sql = """
            UPDATE users
            SET role_id = ?,
                full_name = ?,
                password = ?,
                email = ?,
                status = ?
            WHERE username = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(1, user.getRoleId());
        statement.setString(2, user.getFullName());
        statement.setString(3, user.getPassword());
        statement.setString(4, user.getEmail());
        statement.setString(5, user.getStatus());
        statement.setString(6, user.getUsername());

        int rows = statement.executeUpdate();

        return rows > 0;

    } catch (SQLException e) {

        System.err.println(
                "Update User Error : " + e.getMessage()
        );

        return false;
    }
}
     
     
     public ResultSet getAllUsers() throws SQLException {

    String sql = """
            SELECT
                u.user_id,
                u.full_name,
                u.username,
                u.email,
                r.role_name,
                u.status
            FROM users u
            INNER JOIN roles r
                ON u.role_id = r.role_id
            ORDER BY u.user_id DESC
            """;

    Connection connection = DatabaseConnection
            .getInstance()
            .getConnection();

    PreparedStatement statement =
            connection.prepareStatement(sql);

    return statement.executeQuery();
}
     
}
