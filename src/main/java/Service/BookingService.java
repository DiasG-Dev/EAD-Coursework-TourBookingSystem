/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;
import Models.Booking;
import MysqlConnection.DatabaseConnection;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author HP
 */
public class BookingService {
    public ResultSet getAllBookings() throws SQLException {

        String sql = """
                SELECT
                    tp.package_name,
                    CONCAT(c.first_name, ' ', c.last_name)
                        AS customer_name,
                    b.booking_date,
                    b.travel_date,
                    b.number_of_people,
                    b.total_amount,
                    b.booking_status,
                     b.booking_id
                FROM bookings b
                INNER JOIN customers c
                    ON b.customer_id = c.customer_id
                INNER JOIN tour_packages tp
                    ON b.package_id = tp.package_id
                ORDER BY b.booking_id DESC
                """;

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        return statement.executeQuery();
    }
    
    public ResultSet getAllCustomersForComboBox() throws SQLException {

    String sql = """
            SELECT
                customer_id,
                first_name,
                last_name
            FROM customers
            ORDER BY first_name ASC
            """;

    Connection connection = DatabaseConnection
            .getInstance()
            .getConnection();

    PreparedStatement statement =
            connection.prepareStatement(sql);

    return statement.executeQuery();
}
    
  public int getCustomerIdByName(String fullName) {

    String sql = """
            SELECT customer_id
            FROM customers
            WHERE CONCAT(first_name, ' ', last_name) = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setString(1, fullName);

        ResultSet resultSet =
                statement.executeQuery();

        if (resultSet.next()) {

            return resultSet.getInt("customer_id");
        }

    } catch (SQLException e) {

        System.err.println(
                "Customer ID Error: "
                + e.getMessage()
        );
    }

    return 0;
}
  
  public ResultSet getActiveTourPackages() throws SQLException {

    String sql = """
            SELECT
                package_id,
                package_name,
                 price_per_person,
                 max_people
            FROM tour_packages
            WHERE status = 'ACTIVE'
            ORDER BY package_name ASC
            """;

    Connection connection = DatabaseConnection
            .getInstance()
            .getConnection();

    PreparedStatement statement =
            connection.prepareStatement(sql);

    return statement.executeQuery();
}
  
  public ResultSet getPackageDetails(String packageName) throws SQLException {

    String sql = """
            SELECT price_per_person, max_people
            FROM tour_packages
            WHERE package_name = ?
            """;

    Connection connection = DatabaseConnection
            .getInstance()
            .getConnection();

    PreparedStatement statement = connection.prepareStatement(sql);
    statement.setString(1, packageName);

    return statement.executeQuery();
}
  
  public int getPackageIdByName(String packageName) {

    String sql = """
            SELECT package_id
            FROM tour_packages
            WHERE package_name = ?
            AND status = 'ACTIVE'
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

            return resultSet.getInt("package_id");
        }

    } catch (SQLException e) {

        System.err.println(
                "Package ID Error: "
                + e.getMessage()
        );
    }

    return 0;
}
  
  public boolean addBooking(Booking booking) {

    String sql = """
            INSERT INTO bookings (
                customer_id,
                package_id,
                user_id,
                booking_date,
                travel_date,
                number_of_people,
                total_amount,
                booking_status
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(1, booking.getCustomerId());
        statement.setInt(2, booking.getPackageId());
        statement.setInt(3, booking.getUserId());
        statement.setDate(4, booking.getBookingDate());
        statement.setDate(5, booking.getTravelDate());
        statement.setInt(6, booking.getNumberOfPeople());
        statement.setBigDecimal(7, booking.getTotalAmount());
        statement.setString(8, booking.getBookingStatus());

        int rowsInserted = statement.executeUpdate();

        return rowsInserted > 0;

    } catch (SQLException e) {

        System.err.println(
                "Booking Add Error: "
                + e.getMessage()
        );

        return false;
    }
}
  
  
  public Booking getBookingByCustomerId(int customerId) {

    String sql = """
            SELECT
                booking_id,
                customer_id,
                package_id,
                user_id,
                booking_date,
                travel_date,
                number_of_people,
                total_amount,
                booking_status
            FROM bookings
            WHERE customer_id = ?
            ORDER BY booking_id DESC
            LIMIT 1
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

            Booking booking = new Booking();

            booking.setBookingId(
                    resultSet.getInt("booking_id")
            );

            booking.setCustomerId(
                    resultSet.getInt("customer_id")
            );

            booking.setPackageId(
                    resultSet.getInt("package_id")
            );

            booking.setUserId(
                    resultSet.getInt("user_id")
            );

            booking.setBookingDate(
                    resultSet.getDate("booking_date")
            );

            booking.setTravelDate(
                    resultSet.getDate("travel_date")
            );

            booking.setNumberOfPeople(
                    resultSet.getInt("number_of_people")
            );

            booking.setTotalAmount(
                    resultSet.getBigDecimal("total_amount")
            );

            booking.setBookingStatus(
                    resultSet.getString("booking_status")
            );

            return booking;
        }

    } catch (SQLException e) {

        System.err.println(
                "Booking Search Error: "
                + e.getMessage()
        );
    }

    return null;
}
  
  
  public String getPackageNameById(int packageId) {

    String sql = """
            SELECT package_name
            FROM tour_packages
            WHERE package_id = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(1, packageId);

        ResultSet resultSet =
                statement.executeQuery();

        if (resultSet.next()) {

            return resultSet.getString(
                    "package_name"
            );
        }

    } catch (SQLException e) {

        System.err.println(
                "Package Name Error: "
                + e.getMessage()
        );
    }

    return null;
}
  
  public boolean updateBooking(Booking booking) {

    String sql = """
            UPDATE bookings
            SET customer_id = ?,
                package_id = ?,
                booking_date = ?,
                travel_date = ?,
                number_of_people = ?,
                total_amount = ?,
                booking_status = ?
            WHERE booking_id = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(
                1,
                booking.getCustomerId()
        );

        statement.setInt(
                2,
                booking.getPackageId()
        );

        statement.setDate(
                3,
                booking.getBookingDate()
        );

        statement.setDate(
                4,
                booking.getTravelDate()
        );

        statement.setInt(
                5,
                booking.getNumberOfPeople()
        );

        statement.setBigDecimal(
                6,
                booking.getTotalAmount()
        );

        statement.setString(
                7,
                booking.getBookingStatus()
        );

        statement.setInt(
                8,
                booking.getBookingId()
        );

        int rowsUpdated =
                statement.executeUpdate();

        return rowsUpdated > 0;

    } catch (SQLException e) {

        System.err.println(
                "Booking Update Error: "
                + e.getMessage()
        );

        return false;
    }
}
  
  public ResultSet getBookingDetails(int bookingId) throws SQLException {

    String sql = """
            SELECT total_amount
            FROM bookings
            WHERE booking_id = ?
            """;

    Connection connection = DatabaseConnection
            .getInstance()
            .getConnection();

    PreparedStatement statement = connection.prepareStatement(sql);
    statement.setInt(1, bookingId);

    return statement.executeQuery();
}
  
  public ResultSet getBookingsForPayment() throws SQLException {

    String sql = """
            SELECT
                b.booking_id,
                CONCAT(c.first_name, ' ', c.last_name) AS customer_name,
                tp.package_name
            FROM bookings b
            INNER JOIN customers c
                ON b.customer_id = c.customer_id
            INNER JOIN tour_packages tp
                ON b.package_id = tp.package_id
            ORDER BY b.booking_id DESC
            """;

    Connection connection = DatabaseConnection
            .getInstance()
            .getConnection();

    PreparedStatement statement =
            connection.prepareStatement(sql);

    return statement.executeQuery();
}
  public BigDecimal getBookingTotalAmount(int bookingId) {

    String sql = """
            SELECT total_amount
            FROM bookings
            WHERE booking_id = ?
            """;

    try {

        Connection connection = DatabaseConnection
                .getInstance()
                .getConnection();

        PreparedStatement statement =
                connection.prepareStatement(sql);

        statement.setInt(1, bookingId);

        ResultSet resultSet =
                statement.executeQuery();

        if (resultSet.next()) {

            return resultSet.getBigDecimal(
                    "total_amount"
            );
        }

    } catch (SQLException e) {

        System.err.println(
                "Booking Amount Search Error: "
                + e.getMessage()
        );
    }

    return null;
}
  
  public ResultSet getBookingEmailDetails(int bookingId)
        throws SQLException {

    String sql = """
            SELECT
                b.booking_id,
                b.travel_date,
                b.number_of_people,
                b.total_amount,

                CONCAT(
                    c.first_name,
                    ' ',
                    c.last_name
                ) AS customer_name,

                c.email AS customer_email,

                tp.package_name

            FROM bookings b

            INNER JOIN customers c
                ON b.customer_id = c.customer_id

            INNER JOIN tour_packages tp
                ON b.package_id = tp.package_id

            WHERE b.booking_id = ?
            """;

    Connection connection =
            DatabaseConnection
                    .getInstance()
                    .getConnection();

    PreparedStatement statement =
            connection.prepareStatement(sql);

    statement.setInt(
            1,
            bookingId
    );

    return statement.executeQuery();
}
  
  
}

