package utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TestReportListener implements ITestListener {

    private final List<String> rows = new ArrayList<>();
    private int passed = 0;
    private int failed = 0;
    private int skipped = 0;

    @Override
    public void onTestSuccess(ITestResult result) {
        passed++;
        addRow(result, "PASS", "#16a34a", "-");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        failed++;
        String error = result.getThrowable() != null ? result.getThrowable().getMessage() : "Error";
        addRow(result, "FAIL", "#dc2626", escapeHtml(error));
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        skipped++;
        addRow(result, "SKIP", "#d97706", "Skipped");
    }

    private void addRow(ITestResult result, String status, String color, String message) {
        long durationMs = result.getEndMillis() - result.getStartMillis();
        String className = result.getTestClass().getName();
        String testName = result.getMethod().getMethodName();
        rows.add("<tr>"
                + "<td>" + className + "</td>"
                + "<td>" + testName + "</td>"
                + "<td style='color:" + color + ";font-weight:bold;'>" + status + "</td>"
                + "<td>" + durationMs + " ms</td>"
                + "<td>" + message + "</td>"
                + "</tr>");
    }

    @Override
    public void onFinish(ITestContext context) {
        File targetDir = new File("target");
        if (!targetDir.exists()) {
            targetDir.mkdirs();
        }
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        int total = passed + failed + skipped;

        String html = "<!DOCTYPE html><html><head><meta charset='UTF-8'>"
                + "<title>OpenCart Automation Report</title>"
                + "<style>"
                + "body{font-family:Arial,sans-serif;margin:30px;background:#f8fafc;color:#0f172a;}"
                + ".summary{display:flex;gap:15px;margin-bottom:20px;}"
                + ".card{background:#fff;padding:15px 25px;border-radius:8px;box-shadow:0 1px 3px rgba(0,0,0,0.1);}"
                + "table{width:100%;border-collapse:collapse;background:#fff;border-radius:8px;overflow:hidden;}"
                + "th,td{padding:12px;border-bottom:1px solid #e2e8f0;text-align:left;font-size:14px;}"
                + "th{background:#1e293b;color:#fff;}"
                + "</style></head><body>"
                + "<h2>OpenCart Automation Execution Report</h2>"
                + "<p>Generated: " + timestamp + "</p>"
                + "<div class='summary'>"
                + "<div class='card'><strong>Total:</strong> " + total + "</div>"
                + "<div class='card' style='color:#16a34a;'><strong>Passed:</strong> " + passed + "</div>"
                + "<div class='card' style='color:#dc2626;'><strong>Failed:</strong> " + failed + "</div>"
                + "<div class='card' style='color:#d97706;'><strong>Skipped:</strong> " + skipped + "</div>"
                + "</div>"
                + "<table><thead><tr><th>Class</th><th>Test Method</th><th>Status</th><th>Duration</th><th>Details</th></tr></thead><tbody>"
                + String.join("", rows)
                + "</tbody></table></body></html>";

        try (FileWriter writer = new FileWriter("target/automation-report.html")) {
            writer.write(html);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}