package com.smartshopper.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExtentReportDemo {

    public static void main(String[] args) throws IOException {

        Files.createDirectories(Path.of("reports"));


        ExtentSparkReporter spark =
                new ExtentSparkReporter("reports/DemoReport.html");

        spark.config().setDocumentTitle("Automation Report");

        spark.config().setReportName("Smart Shopper Demo Report");

        spark.config().setTheme(Theme.DARK);

        ExtentReports extent = new ExtentReports();

        extent.attachReporter(spark);

        ExtentTest test1 = extent.createTest("Demo Login Test");

        test1.info("Sample browser launch");

        test1.info("Sample login operation");

        test1.pass("Sample login successful");

        ExtentTest test2 = extent.createTest("Demo Cart Test");

        test2.info("Sample add to cart operation");

        test2.fail("Sample failure: Cart count mismatch");

        ExtentTest test3 = extent.createTest("Demo Checkout Test");

        test3.skip("Sample skip: Cart test failed");

        extent.flush();

        System.out.println("Report generated successfully");

        System.out.println(
                Path.of("reports/DemoReport.html").toAbsolutePath()
        );
    }
}