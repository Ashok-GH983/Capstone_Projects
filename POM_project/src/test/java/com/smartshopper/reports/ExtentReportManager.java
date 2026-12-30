package com.smartshopper.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ExtentReportManager {

    private static ExtentReports extent;

    private ExtentReportManager() {

    }

    public static synchronized ExtentReports getInstance() {

        if (extent == null) {

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern(
                            "yyyy_MM_dd_HH_mm_ss_SSS"
                    ));

            String reportPath =
                    "reports/SmartShopperReport_" +
                            timestamp + ".html";

            try {

                Files.createDirectories(Path.of("reports"));

            } catch (IOException e) {

                throw new UncheckedIOException(e);
            }

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(reportPath);

            spark.config().setDocumentTitle(
                    "Automation Test Report"
            );

            spark.config().setReportName(
                    "Smart Shopper Automation Report"
            );

            spark.config().setTheme(Theme.DARK);

            ExtentReports report = new ExtentReports();

            report.attachReporter(spark);

            report.setSystemInfo("Project", "Smart Shopper");

            report.setSystemInfo("Tester", "Akula Ashok Kumar");

            report.setSystemInfo("Browser", "Chrome");

            report.setSystemInfo(
                    "Operating System",
                    System.getProperty("os.name")
            );

            report.setSystemInfo(
                    "Java Version",
                    System.getProperty("java.version")
            );

            extent = report;

            System.out.println(
                    "Report Location: " +
                            Path.of(reportPath).toAbsolutePath()
            );
        }

        return extent;
    }

    public static synchronized void flushReport() {

        if (extent != null) {

            try {
                extent.flush();
            } finally {
                extent = null;
            }
        }
    }
}