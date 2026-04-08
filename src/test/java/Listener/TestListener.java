package Listener;

import Utilities.DriverFactory;
import Utilities.ScreenshotUtils;
import Utilities.ReportGenerator;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    
    @Override
    public void onTestSuccess(ITestResult result) {
        takeScreenshot(result, "PASSED");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        takeScreenshot(result, "FAILED");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        takeScreenshot(result, "SKIPPED");
    }

    @Override
    public void onFinish(ITestContext context) {
        // Generate final report after all tests complete
        int totalTests = context.getAllTestMethods().length;
        int passedTests = context.getPassedTests().size();
        int failedTests = context.getFailedTests().size();
        int skippedTests = context.getSkippedTests().size();
        long duration = context.getEndDate().getTime() - context.getStartDate().getTime();
        
        ReportGenerator.generateFinalReport(totalTests, passedTests, failedTests, skippedTests, duration, context.getStartDate(), context.getEndDate());
    }

    private void takeScreenshot(ITestResult result, String status) {
        ScreenshotUtils.captureScreenshot(
                DriverFactory.getDriver(),
                result.getName() + "_" + status
        );
    }

}
