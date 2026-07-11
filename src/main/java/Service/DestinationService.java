/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;
import Models.Destination;
import MysqlConnection.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author HP
 */
public class DestinationService {
    
    
     public ResultSet getAllDestinations() throws SQLException {

        String sql = """
                SELECT
                    destination_id,
                    destination_name,
                    location,
                    description
                FROM destinations
                ORDER BY destination_id DESC
                """;

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        return statement.executeQuery();
    }
     
     public boolean addDestination(Destination destination) {

    String sql = """
            INSERT INTO destinations (
                destination_name,
                location,
                description,
                status
            )
            VALUES (?, ?, ?, ?)
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(
                1,
                destination.getDestinationName()
        );

        statement.setString(
                2,
                destination.getLocation()
        );

        statement.setString(
                3,
                destination.getDescription()
        );

        statement.setString(
                4,
                destination.getStatus()
        );

        int rowsInserted = statement.executeUpdate();

        return rowsInserted > 0;

    } catch (SQLException e) {

        System.err.println(
                "Destination Add Error: "
                + e.getMessage()
        );

        return false;
    }
}
     
     
     public Destination getDestinationByName(String destinationName) {

    String sql = """
            SELECT
                destination_id,
                destination_name,
                location,
                description,
                status
            FROM destinations
            WHERE destination_name = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(1, destinationName);

        ResultSet resultSet =
                statement.executeQuery();

        if (resultSet.next()) {

            Destination destination =
                    new Destination();

            destination.setDestinationId(
                    resultSet.getInt("destination_id")
            );

            destination.setDestinationName(
                    resultSet.getString("destination_name")
            );

            destination.setLocation(
                    resultSet.getString("location")
            );

            destination.setDescription(
                    resultSet.getString("description")
            );

            destination.setStatus(
                    resultSet.getString("status")
            );

            return destination;
        }

    } catch (SQLException e) {

        System.err.println(
                "Destination Search Error: "
                + e.getMessage()
        );
    }

    return null;
}
     
     public boolean updateDestination(Destination destination) {

    String sql = """
            UPDATE destinations
            SET destination_name = ?,
                location = ?,
                description = ?
            WHERE destination_id = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(
                1,
                destination.getDestinationName()
        );

        statement.setString(
                2,
                destination.getLocation()
        );

        statement.setString(
                3,
                destination.getDescription()
        );

        statement.setInt(
                4,
                destination.getDestinationId()
        );

        int rowsUpdated = statement.executeUpdate();

        return rowsUpdated > 0;

    } catch (SQLException e) {

        System.err.println(
                "Destination Update Error: "
                + e.getMessage()
        );

        return false;
    }
}
     
     public ResultSet getActiveDestinations() throws SQLException {

    String sql = """
            SELECT
                destination_id,
                destination_name
            FROM destinations
            WHERE status = 'ACTIVE'
            ORDER BY destination_name ASC
            """;

    Connection connection = DatabaseConnection
            .getInstance()
            .getConnection();

    PreparedStatement statement =
            connection.prepareStatement(sql);

    return statement.executeQuery();
}
     
     public int getDestinationIdByName(String destinationName) {

    String sql = """
            SELECT destination_id
            FROM destinations
            WHERE destination_name = ?
            AND status = 'ACTIVE'
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(1, destinationName);

        ResultSet resultSet =
                statement.executeQuery();

        if (resultSet.next()) {
            return resultSet.getInt("destination_id");
        }

    } catch (SQLException e) {

        System.err.println(
                "Destination ID Error: "
                + e.getMessage()
        );
    }

    return 0;
}
     
      public String getDestinationNameById(int destinationId) {

    String sql = """
            SELECT destination_name
            FROM destinations
            WHERE destination_id = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(1, destinationId);

        ResultSet resultSet =
                statement.executeQuery();

        if (resultSet.next()) {

            return resultSet.getString(
                    "destination_name"
            );
        }

    } catch (SQLException e) {

        System.err.println(
                "Destination Name Error: "
                + e.getMessage()
        );
    }

    return null;
}
}

