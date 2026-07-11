/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;
import MysqlConnection.DatabaseConnection;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;
/**
 *
 * @author HP
 */
public class ReportService {
  public void showBookingSummaryReport() {

        try {

            Connection connection = DatabaseConnection
                    .getInstance()
                    .getConnection();

            InputStream reportStream =
                    ReportService.class.getResourceAsStream(
                            "/Reports/BookingSummary.jasper"
                    );

            if (reportStream == null) {

                System.err.println(
                        "BookingSummary.jasper not found"
                );

                return;
            }

            InputStream logoStream =
                    ReportService.class.getResourceAsStream(
                            "/Reports/cherry.jpg"
                    );

            if (logoStream == null) {

                System.err.println(
                        "cherry.jpg not found"
                );

                return;
            }

            Map<String, Object> parameters =
                    new HashMap<>();

            parameters.put(
                    "REPORT_LOGO",
                    logoStream
            );

            JasperPrint jasperPrint =
                    JasperFillManager.fillReport(
                            reportStream,
                            parameters,
                            connection
                    );

            JasperViewer.viewReport(
                    jasperPrint,
                    false
            );

        } catch (Exception e) {

            System.err.println(
                    "Report Error: "
                    + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}


