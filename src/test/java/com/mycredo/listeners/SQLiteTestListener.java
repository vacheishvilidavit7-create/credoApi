package com.mycredo.listeners;

import org.testng.ITestListener;
import com.mycredo.utils.SQLiteHelper;
import org.testng.ITestResult;

public class SQLiteTestListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = getTestName(result);
        SQLiteHelper.save(testName, "PASSED");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = getTestName(result);
        SQLiteHelper.save(testName, "FAILED");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = getTestName(result);
        SQLiteHelper.save(testName, "SKIPPED");
    }

    private String getTestName(ITestResult result) {
        return result.getName();
    }
}
