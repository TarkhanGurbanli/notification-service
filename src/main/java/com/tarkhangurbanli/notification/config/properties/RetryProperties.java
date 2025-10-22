package com.tarkhangurbanli.notification.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "notification.retry")
public record RetryProperties(
        int maxAttempts,
        long delay
) {}
