/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;
import Models.TourPackage;
import MysqlConnection.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author HP
 */
public class TourPackageService {
    
    
     public ResultSet getAllTourPackages() throws SQLException {

        String sql = """
                SELECT
                    tp.package_id,
                    tp.package_name,
                    d.destination_name,
                    tp.description,
                    tp.price_per_person,
                    tp.status
                FROM tour_packages tp
                INNER JOIN destinations d
                    ON tp.destination_id = d.destination_id
                ORDER BY tp.package_id DESC
                """;

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        return statement.executeQuery();
    }
     
     
     
     public boolean addTourPackage(TourPackage tourPackage) {

    String sql = """
            INSERT INTO tour_packages (
                destination_id,
                package_name,
                description,
                duration_days,
                price_per_person,
                max_people,
                status
            )
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(
                1,
                tourPackage.getDestinationId()
        );

        statement.setString(
                2,
                tourPackage.getPackageName()
        );

        statement.setString(
                3,
                tourPackage.getDescription()
        );

        statement.setInt(
                4,
                tourPackage.getDurationDays()
        );

        statement.setBigDecimal(
                5,
                tourPackage.getPricePerPerson()
        );

        statement.setInt(
                6,
                tourPackage.getMaxPeople()
        );

        statement.setString(
                7,
                tourPackage.getStatus()
        );

        int rowsInserted = statement.executeUpdate();

        return rowsInserted > 0;

    } catch (SQLException e) {

        System.err.println(
                "Tour Package Add Error: "
                + e.getMessage()
        );

        return false;
    }
}
     
     
     public TourPackage getTourPackageByName(String packageName) {

    String sql = """
            SELECT
                package_id,
                destination_id,
                package_name,
                description,
                duration_days,
                price_per_person,
                max_people,
                status
            FROM tour_packages
            WHERE package_name = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(1, packageName);

        ResultSet resultSet =
                statement.executeQuery();

        if (resultSet.next()) {

            TourPackage tourPackage =
                    new TourPackage();

            tourPackage.setPackageId(
                    resultSet.getInt("package_id")
            );

            tourPackage.setDestinationId(
                    resultSet.getInt("destination_id")
            );

            tourPackage.setPackageName(
                    resultSet.getString("package_name")
            );

            tourPackage.setDescription(
                    resultSet.getString("description")
            );

            tourPackage.setDurationDays(
                    resultSet.getInt("duration_days")
            );

            tourPackage.setPricePerPerson(
                    resultSet.getBigDecimal("price_per_person")
            );

            tourPackage.setMaxPeople(
                    resultSet.getInt("max_people")
            );

            tourPackage.setStatus(
                    resultSet.getString("status")
            );

            return tourPackage;
        }

    } catch (SQLException e) {

        System.err.println(
                "Tour Package Search Error: "
                + e.getMessage()
        );
    }

    return null;
}
     
    public boolean updateTourPackage(TourPackage tourPackage) {

    String sql = """
            UPDATE tour_packages
            SET destination_id = ?,
                package_name = ?,
                description = ?,
                duration_days = ?,
                price_per_person = ?,
                max_people = ?,
                status = ?
            WHERE package_id = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(
                1,
                tourPackage.getDestinationId()
        );

        statement.setString(
                2,
                tourPackage.getPackageName()
        );

        statement.setString(
                3,
                tourPackage.getDescription()
        );

        statement.setInt(
                4,
                tourPackage.getDurationDays()
        );

        statement.setBigDecimal(
                5,
                tourPackage.getPricePerPerson()
        );

        statement.setInt(
                6,
                tourPackage.getMaxPeople()
        );

        statement.setString(
                7,
                tourPackage.getStatus()
        );

        statement.setInt(
                8,
                tourPackage.getPackageId()
        );

        int rowsUpdated = statement.executeUpdate();

        return rowsUpdated > 0;

    } catch (SQLException e) {

        System.err.println(
                "Tour Package Update Error: "
                + e.getMessage()
        );

        return false;
    }
}
    
    
    
}
