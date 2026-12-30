package com.smartshopper.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.smartshopper.reports.ExtentReportManager;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener
        implements ITestListener, ISuiteListener {

    private ExtentReports extent;


    @Override
    public void onStart(ISuite suite) {

        extent = ExtentReportManager.getInstance();

        System.out.println(
                "Suite Started: " + suite.getName()
        );
    }



    @Override
    public void onStart(ITestContext context) {

        System.out.println(
                "Execution Started: " + context.getName()
        );
    }

    // Create or retrieve the report entry

    private ExtentTest getTest(ITestResult result) {

        ExtentTest test =
                (ExtentTest) result.getAttribute("extentTest");

        if (test == null) {

            String testName = result.getName();

            String className = result.getTestClass()
                    .getRealClass()
                    .getSimpleName();

            test = extent.createTest(testName);

            test.assignCategory(className);

            result.setAttribute("extentTest", test);
        }

        return test;
    }


    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest test = getTest(result);

        test.info("Test execution started");

        System.out.println(
                "Test Started: " + result.getName()
        );
    }



    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentTest test = getTest(result);

        test.pass("Test executed successfully");

        System.out.println(
                "Test Passed: " + result.getName()
        );
    }


    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest test = getTest(result);

        test.fail("Test execution failed");

        if (result.getThrowable() != null) {

            test.fail(result.getThrowable());
        }

        System.out.println(
                "Test Failed: " + result.getName()
        );
    }



    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTest test = getTest(result);

        test.skip("Test execution skipped");

        if (result.getThrowable() != null) {

            test.skip(result.getThrowable());
        }

        System.out.println(
                "Test Skipped: " + result.getName()
        );
    }


    @Override
    public void onFinish(ITestContext context) {

        System.out.println(
                "Execution Completed: " + context.getName()
        );

        System.out.println(
                "Passed: " + context.getPassedTests().size()
        );

        System.out.println(
                "Failed: " + context.getFailedTests().size()
        );

        System.out.println(
                "Skipped: " + context.getSkippedTests().size()
        );
    }

    @Override
    public void onFinish(ISuite suite) {

        ExtentReportManager.flushReport();

        System.out.println(
                "Extent Report Generated Successfully"
        );
    }
}