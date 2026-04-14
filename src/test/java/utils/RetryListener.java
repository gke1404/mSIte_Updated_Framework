package utils;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class RetryListener implements ITestListener {

    @Override
    public void onTestSkipped(ITestResult result) {
        if (isRetried(result)) {
            System.out.println("RETRY ATTEMPT FAILED: " + formatWithAttempt(result));
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        if (isRetried(result)) {
            System.out.println("RETRY SUCCEEDED: " + formatWithAttempt(result));
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        if (!isRetried(result)) {
            System.out.println("FINAL FAILURE AFTER RETRIES: " + formatWithAttempt(result));
        }
    }

    private String formatWithAttempt(ITestResult result) {
        Object retryAttempt = result.getAttribute("retryAttempt");
        Object maxRetryCount = result.getAttribute("maxRetryCount");
        return String.format(
                "%s [attempt=%s/%s]",
                result.getMethod().getQualifiedName(),
                retryAttempt == null ? "0" : retryAttempt,
                maxRetryCount == null ? "0" : maxRetryCount
        );
    }

    private boolean isRetried(ITestResult result) {
        Object retryAttempt = result.getAttribute("retryAttempt");
        if (retryAttempt instanceof Integer) {
            return ((Integer) retryAttempt) > 0;
        }
        return result.wasRetried();
    }
}
