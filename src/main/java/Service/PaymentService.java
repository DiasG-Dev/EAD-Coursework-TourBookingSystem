/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;
import Models.Payment;
import MysqlConnection.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
/**
 *
 * @author HP
 */
public class PaymentService {
    
     
 public boolean addPayment(Payment payment) {

    String paymentSql = """
            INSERT INTO payments (
                booking_id,
                payment_date,
                amount,
                payment_method,
                payment_status,
                reference_number
            )
            VALUES (?, ?, ?, ?, ?, ?)
            """;

    String bookingSql = """
            UPDATE bookings
            SET booking_status = 'PAID'
            WHERE booking_id = ?
            """;

    Connection connection = null;

    try {

        connection = DatabaseConnection
                .getInstance()
                .getConnection();

        connection.setAutoCommit(false);

        // Add payment
        PreparedStatement paymentStatement =
                connection.prepareStatement(paymentSql);

        paymentStatement.setInt(
                1,
                payment.getBookingId()
        );

        paymentStatement.setDate(
                2,
                payment.getPaymentDate()
        );

        paymentStatement.setBigDecimal(
                3,
                payment.getAmount()
        );

        paymentStatement.setString(
                4,
                payment.getPaymentMethod()
        );

        paymentStatement.setString(
                5,
                payment.getPaymentStatus()
        );

        paymentStatement.setString(
                6,
                payment.getReferenceNumber()
        );

        int paymentRows =
                paymentStatement.executeUpdate();

        // Update booking status
        PreparedStatement bookingStatement =
                connection.prepareStatement(bookingSql);

        bookingStatement.setInt(
                1,
                payment.getBookingId()
        );

        int bookingRows =
                bookingStatement.executeUpdate();

        if (paymentRows > 0 && bookingRows > 0) {

            connection.commit();

            return true;
        }

        connection.rollback();

        return false;

    } catch (SQLException e) {

        try {

            if (connection != null) {
                connection.rollback();
            }

        } catch (SQLException rollbackException) {

            System.err.println(
                    "Rollback Error: "
                    + rollbackException.getMessage()
            );
        }

        System.err.println(
                "Payment Add Error: "
                + e.getMessage()
        );

        return false;

    } finally {

        try {

            if (connection != null) {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {

            System.err.println(
                    "Auto Commit Error: "
                    + e.getMessage()
            );
        }
    }
}
}


