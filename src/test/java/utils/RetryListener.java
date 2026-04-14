package utils.utils;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class RetryListener implements ITestListener {

    @Override
    public void onTestSkipped(ITestResult result) {
        if (result.wasRetried()) {
            System.out.println("Retried attempt skipped: " + result.getMethod().getQualifiedName());
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        if (result.wasRetried()) {
            System.out.println("Retry succeeded: " + result.getMethod().getQualifiedName());
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        if (!result.wasRetried()) {
            System.out.println("Final failure after retries: " + result.getMethod().getQualifiedName());
        }
    }
}
