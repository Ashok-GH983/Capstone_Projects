package com.ashok.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    @Override public void onTestStart(ITestResult result) { System.out.println("[LISTENER] STARTED: " + result.getName()); }
    @Override public void onTestSuccess(ITestResult result) { System.out.println("[LISTENER] PASSED: " + result.getName()); }
    @Override public void onTestFailure(ITestResult result) {
        System.out.println("[LISTENER] FAILED: " + result.getName());
        if (result.getThrowable() != null) System.out.println(result.getThrowable().getMessage());
    }
    @Override public void onTestSkipped(ITestResult result) { System.out.println("[LISTENER] SKIPPED: " + result.getName()); }
}
