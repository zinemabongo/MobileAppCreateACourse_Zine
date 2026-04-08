package Utilities;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class ReportGenerator {

    public static void generateFinalReport(int totalTests, int passed, int failed, int skipped, long duration, Date startDate, Date endDate) {
        String reportPath = "final_report.html";
        
        // Convert Date objects to LocalDateTime for formatting
        LocalDateTime runDateTime = LocalDateTime.ofInstant(startDate.toInstant(), ZoneId.systemDefault());
        LocalDateTime endDateTime = LocalDateTime.ofInstant(endDate.toInstant(), ZoneId.systemDefault());
        
        String runDateTimeFormatted = runDateTime.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy - HH:mm:ss"));
        String endDateTimeFormatted = endDateTime.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy - HH:mm:ss"));
        String reportGeneratedTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        
        String htmlContent = "<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "    <title>Mobile App Create a Course - Test Report</title>\n" +
                "    <style>\n" +
                "        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f9f9f9; }\n" +
                "        .container { max-width: 1000px; margin: 0 auto; background-color: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }\n" +
                "        h1 { color: #333; text-align: center; }\n" +
                "        .summary { background-color: #f4f4f4; padding: 15px; border-radius: 5px; margin-bottom: 20px; }\n" +
                "        .summary-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 15px; }\n" +
                "        .stat-box { background-color: white; padding: 10px; border-radius: 4px; border-left: 4px solid #007bff; }\n" +
                "        .stat-label { font-size: 12px; color: #666; text-transform: uppercase; }\n" +
                "        .stat-value { font-size: 24px; font-weight: bold; margin-top: 5px; }\n" +
                "        .passed { color: #28a745; border-left-color: #28a745; }\n" +
                "        .failed { color: #dc3545; border-left-color: #dc3545; }\n" +
                "        .skipped { color: #ffc107; border-left-color: #ffc107; }\n" +
                "        .total { color: #007bff; border-left-color: #007bff; }\n" +
                "        .test-info { margin-top: 20px; padding: 15px; background-color: #e8f4f8; border-radius: 5px; }\n" +
                "        .test-info p { margin: 8px 0; }\n" +
                "        .test-info strong { color: #333; }\n" +
                "        table { width: 100%; border-collapse: collapse; margin-top: 20px; }\n" +
                "        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }\n" +
                "        th { background-color: #f2f2f2; font-weight: bold; }\n" +
                "        tr:nth-child(even) { background-color: #f9f9f9; }\n" +
                "        .test-pass { color: #28a745; font-weight: bold; }\n" +
                "        .test-fail { color: #dc3545; font-weight: bold; }\n" +
                "        .test-skip { color: #ffc107; font-weight: bold; }\n" +
                "        .footer { text-align: right; color: #666; font-size: 12px; margin-top: 30px; border-top: 1px solid #ddd; padding-top: 10px; }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div class=\"container\">\n" +
                "        <h1>Mobile App Create a Course - Automation Test Report</h1>\n" +
                "        <div class=\"summary\">\n" +
                "            <h2>Test Summary</h2>\n" +
                "            <div class=\"summary-grid\">\n" +
                "                <div class=\"stat-box total\">\n" +
                "                    <div class=\"stat-label\">Total Tests</div>\n" +
                "                    <div class=\"stat-value\">" + totalTests + "</div>\n" +
                "                </div>\n" +
                "                <div class=\"stat-box passed\">\n" +
                "                    <div class=\"stat-label\">Passed</div>\n" +
                "                    <div class=\"stat-value\">" + passed + "</div>\n" +
                "                </div>\n" +
                "                <div class=\"stat-box failed\">\n" +
                "                    <div class=\"stat-label\">Failed</div>\n" +
                "                    <div class=\"stat-value\">" + failed + "</div>\n" +
                "                </div>\n" +
                "                <div class=\"stat-box skipped\">\n" +
                "                    <div class=\"stat-label\">Skipped</div>\n" +
                "                    <div class=\"stat-value\">" + skipped + "</div>\n" +
                "                </div>\n" +
                "            </div>\n" +
                "        </div>\n" +
                "        <div class=\"test-info\">\n" +
                "            <p><strong>Test Suite Duration:</strong> " + (duration / 1000) + " seconds</p>\n" +
                "            <p><strong>Test Run Started:</strong> " + runDateTimeFormatted + "</p>\n" +
                "            <p><strong>Test Run Ended:</strong> " + endDateTimeFormatted + "</p>\n" +
                "        </div>\n" +
                "        <div class=\"footer\">Report generated: " + reportGeneratedTime + "</div>\n" +
                "    </div>\n" +
                "</body>\n" +
                "</html>";

        try (FileWriter writer = new FileWriter(reportPath)) {
            writer.write(htmlContent);
            System.out.println("✓ Final report generated successfully: " + reportPath);
        } catch (IOException e) {
            System.err.println("✗ Error generating final report: " + e.getMessage());
        }
    }
}


