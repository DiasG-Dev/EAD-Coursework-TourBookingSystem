/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;
/**
 *
 * @author HP
 */
public class EmailService {
    private static final String EMAIL =
            "gihandias.info@gmail.com";

    private static final String APP_PASSWORD =
            "ylcb erto ecuh pvax";

    public boolean sendBookingConfirmation(
            String customerEmail,
            String customerName,
            int bookingId,
            String packageName,
            String travelDate,
            String numberOfPeople,
            String totalAmount
    ) {

        Properties properties = new Properties();

        properties.put(
                "mail.smtp.auth",
                "true"
        );

        properties.put(
                "mail.smtp.starttls.enable",
                "true"
        );

        properties.put(
                "mail.smtp.host",
                "smtp.gmail.com"
        );

        properties.put(
                "mail.smtp.port",
                "587"
        );

        Session session = Session.getInstance(
                properties,
                new Authenticator() {

                    @Override
                    protected PasswordAuthentication
                            getPasswordAuthentication() {

                        return new PasswordAuthentication(
                                EMAIL,
                                APP_PASSWORD
                        );
                    }
                }
        );

        try {

            Message message =
                    new MimeMessage(session);

            message.setFrom(
                    new InternetAddress(EMAIL)
            );

            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(customerEmail)
            );

            message.setSubject(
                    "Booking Confirmed - Booking #" + bookingId
            );

           

           String emailTemplate =
                    createBookingEmailTemplate(
                            customerName,
                            bookingId,
                            packageName,
                            travelDate,
                            numberOfPeople,
                            totalAmount
                    );

            message.setContent(
                    emailTemplate,
                    "text/html; charset=utf-8"
            );

            Transport.send(message);

            System.out.println(
                    "Booking confirmation email sent successfully"
            );

            return true;

        } catch (MessagingException e) {

            System.err.println(
                    "Email Error: " + e.getMessage()
            );

            e.printStackTrace();

            return false;
        }
    }
    
    private String createBookingEmailTemplate(
            String customerName,
            int bookingId,
            String packageName,
            String travelDate,
            String numberOfPeople,
            String totalAmount
    ) {

        return """
        <!DOCTYPE html>
        <html>
        <body style="
            margin:0;
            padding:0;
            background-color:#f4f6f8;
            font-family:Arial, Helvetica, sans-serif;
        ">

            <table width="100%%"
                   cellpadding="0"
                   cellspacing="0"
                   style="background-color:#f4f6f8;
                          padding:30px 10px;">

                <tr>
                    <td align="center">

                        <table width="600"
                               cellpadding="0"
                               cellspacing="0"
                               style="
                                   max-width:600px;
                                   background-color:#ffffff;
                                   border-radius:10px;
                                   overflow:hidden;
                                   box-shadow:
                                   0 4px 12px rgba(0,0,0,0.08);
                               ">

                            <!-- HEADER -->

                            <tr>
                                <td style="
                                    background-color:#111827;
                                    padding:30px;
                                    text-align:center;
                                ">

                                    <h1 style="
                                        margin:0;
                                        color:#ffffff;
                                        font-size:26px;
                                    ">
                                        Tour Booking System
                                    </h1>

                                    <p style="
                                        color:#d1d5db;
                                        margin:8px 0 0;
                                    ">
                                        Booking Confirmation
                                    </p>

                                </td>
                            </tr>


                            <!-- SUCCESS -->

                            <tr>
                                <td style="
                                    padding:30px 40px 10px;
                                    text-align:center;
                                ">

                                    <div style="
                                        font-size:50px;
                                        margin-bottom:10px;
                                    ">
                                        ✓
                                    </div>

                                    <h2 style="
                                        color:#16a34a;
                                        margin:0;
                                    ">
                                        Booking Confirmed
                                    </h2>

                                    <p style="
                                        color:#6b7280;
                                        font-size:15px;
                                    ">
                                        Your payment has been
                                        successfully received.
                                    </p>

                                </td>
                            </tr>


                            <!-- CUSTOMER MESSAGE -->

                            <tr>
                                <td style="
                                    padding:10px 40px;
                                    color:#374151;
                                    font-size:15px;
                                    line-height:1.6;
                                ">

                                    <p>
                                        Dear <strong>%s</strong>,
                                    </p>

                                    <p>
                                        Thank you for choosing our
                                        Tour Booking System.
                                        Your booking has been confirmed
                                        successfully.
                                    </p>

                                </td>
                            </tr>


                            <!-- BOOKING DETAILS -->

                            <tr>
                                <td style="
                                    padding:10px 40px 30px;
                                ">

                                    <table width="100%%"
                                           cellpadding="12"
                                           cellspacing="0"
                                           style="
                                               background-color:#f9fafb;
                                               border-radius:8px;
                                               color:#374151;
                                               font-size:14px;
                                           ">

                                        <tr>
                                            <td>
                                                <strong>
                                                    Booking ID
                                                </strong>
                                            </td>

                                            <td align="right">
                                                #%d
                                            </td>
                                        </tr>

                                        <tr>
                                            <td>
                                                <strong>
                                                    Tour Package
                                                </strong>
                                            </td>

                                            <td align="right">
                                                %s
                                            </td>
                                        </tr>

                                        <tr>
                                            <td>
                                                <strong>
                                                    Travel Date
                                                </strong>
                                            </td>

                                            <td align="right">
                                                %s
                                            </td>
                                        </tr>

                                        <tr>
                                            <td>
                                                <strong>
                                                    Number of People
                                                </strong>
                                            </td>

                                            <td align="right">
                                                %s
                                            </td>
                                        </tr>

                                        <tr>
                                            <td>
                                                <strong>
                                                    Total Amount
                                                </strong>
                                            </td>

                                            <td align="right"
                                                style="
                                                    color:#16a34a;
                                                    font-size:18px;
                                                    font-weight:bold;
                                                ">
                                                %s
                                            </td>
                                        </tr>

                                    </table>

                                </td>
                            </tr>


                            <!-- STATUS -->

                            <tr>
                                <td align="center"
                                    style="
                                        padding:0 40px 30px;
                                    ">

                                    <span style="
                                        display:inline-block;
                                        background-color:#dcfce7;
                                        color:#166534;
                                        padding:8px 18px;
                                        border-radius:20px;
                                        font-size:13px;
                                        font-weight:bold;
                                    ">
                                        PAYMENT PAID
                                    </span>

                                    &nbsp;

                                    <span style="
                                        display:inline-block;
                                        background-color:#dbeafe;
                                        color:#1e40af;
                                        padding:8px 18px;
                                        border-radius:20px;
                                        font-size:13px;
                                        font-weight:bold;
                                    ">
                                        BOOKING CONFIRMED
                                    </span>

                                </td>
                            </tr>


                            <!-- MESSAGE -->

                            <tr>
                                <td style="
                                    padding:20px 40px 35px;
                                    text-align:center;
                                    color:#6b7280;
                                    line-height:1.6;
                                ">

                                    <p>
                                        We hope you have an amazing
                                        journey and create wonderful
                                        memories.
                                    </p>

                                    <p>
                                        Have a safe and pleasant trip!
                                    </p>

                                </td>
                            </tr>


                            <!-- FOOTER -->

                            <tr>
                                <td style="
                                    background-color:#111827;
                                    padding:25px;
                                    text-align:center;
                                    color:#9ca3af;
                                    font-size:12px;
                                ">

                                    <strong style="
                                        color:#ffffff;
                                    ">
                                        Tour Booking System
                                    </strong>

                                    <br><br>

                                    This is an automatically generated
                                    booking confirmation email.

                                    <br>

                                    Please do not reply to this email.

                                </td>
                            </tr>

                        </table>

                    </td>
                </tr>

            </table>

        </body>
        </html>
        """.formatted(
                customerName,
                bookingId,
                packageName,
                travelDate,
                numberOfPeople,
                totalAmount
        );
    }
}

