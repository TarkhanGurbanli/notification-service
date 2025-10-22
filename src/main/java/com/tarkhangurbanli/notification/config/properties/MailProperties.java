package com.tarkhangurbanli.notification.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "notification.mail")
public record MailProperties(
        String from,
        String fromName
) {
}
