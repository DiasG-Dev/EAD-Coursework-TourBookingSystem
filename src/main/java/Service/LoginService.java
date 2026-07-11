package Service;

import Models.User;
import MysqlConnection.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginService {

    public User login(String username, String password) {

    String sql = """
            SELECT user_id,
                   role_id,
                   full_name,
                   username,
                   email,
                   status
            FROM users
            WHERE username = ?
            AND password = ?
            AND status = 'Active'
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(1, username);
        statement.setString(2, password);

        ResultSet resultSet = statement.executeQuery();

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
                "Login Error: " + e.getMessage()
        );
    }

    return null;
}
}