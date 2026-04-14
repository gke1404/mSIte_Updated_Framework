package utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RetryAnalyzer implements IRetryAnalyzer {

    private static final int MAX_RETRY_COUNT = 1;
    private static final Map<String, Integer> RETRY_COUNTS = new ConcurrentHashMap<>();

    @Override
    public boolean retry(ITestResult result) {
        String key = invocationKey(result);
        int currentRetryCount = RETRY_COUNTS.getOrDefault(key, 0);

        if (currentRetryCount < MAX_RETRY_COUNT) {
            int nextRetryCount = currentRetryCount + 1;
            RETRY_COUNTS.put(key, nextRetryCount);
            result.setAttribute("retryAttempt", nextRetryCount);
            result.setAttribute("maxRetryCount", MAX_RETRY_COUNT);

            System.out.println(String.format(
                    "RETRYING (%d/%d): %s",
                    nextRetryCount,
                    MAX_RETRY_COUNT,
                    key
            ));
            return true;
        }

        RETRY_COUNTS.remove(key);
        result.setAttribute("retryAttempt", currentRetryCount);
        result.setAttribute("maxRetryCount", MAX_RETRY_COUNT);
        System.out.println(String.format(
                "NO MORE RETRIES (%d/%d): %s",
                currentRetryCount,
                MAX_RETRY_COUNT,
                key
        ));
        return false;
    }

    private String invocationKey(ITestResult result) {
        return result.getMethod().getQualifiedName() + "::" + Arrays.deepToString(result.getParameters());
    }
}
