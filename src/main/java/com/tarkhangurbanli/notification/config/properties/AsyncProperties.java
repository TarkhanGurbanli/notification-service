package com.tarkhangurbanli.notification.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "notification.async")
public record AsyncProperties(
        int corePoolSize,
        int maxPoolSize,
        int queueCapacity
) {}

