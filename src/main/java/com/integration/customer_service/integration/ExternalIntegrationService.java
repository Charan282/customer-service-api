package com.integration.customer_service.integration;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ExternalIntegrationService {
    private static final Logger log = LoggerFactory.getLogger(ExternalIntegrationService.class);
    @Retryable(
        value = RuntimeException.class,
        maxAttempts = 3,
        backoff = @Backoff(delay = 2000)
    )
    public void simulateExternalCall() {
        log.info("Calling external system...");
//        log.error("External system permanently failed after retries", ex);
        throw new RuntimeException("External system failed");
    }

    @Recover
    public void recover(RuntimeException ex) {
        log.error("External system permanently failed after retries");
    }

}

