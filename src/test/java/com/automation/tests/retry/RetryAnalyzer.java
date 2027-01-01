package com.automation.tests.retry;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

import com.automation.tests.utils.LoggerUtils;

import org.apache.logging.log4j.Logger;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private static final int MAX_RETRY_COUNT = 2;

    private static final Logger logger =
            LoggerUtils.getLogger(RetryAnalyzer.class);

    private static final ConcurrentMap<String, AtomicInteger> RETRY_COUNTS =
            new ConcurrentHashMap<>();

    @Override
    public boolean retry(ITestResult result) {
        Object[] parameters = result.getParameters();
        String invocationKey = result.getMethod().getQualifiedName()
                + ":"
                + (parameters.length == 0
                        ? "no-parameters"
                        : System.identityHashCode(parameters[0]));

        AtomicInteger retryCount = RETRY_COUNTS.computeIfAbsent(
                invocationKey,
                key -> new AtomicInteger()
        );
        int currentRetry = retryCount.incrementAndGet();

        if (currentRetry <= MAX_RETRY_COUNT) {
            logger.info(
                    "Retrying failed test: {} | Retry: {}",
                    result.getName(),
                    currentRetry
            );
            return true;
        }

        RETRY_COUNTS.remove(invocationKey, retryCount);
        return false;
    }
}
