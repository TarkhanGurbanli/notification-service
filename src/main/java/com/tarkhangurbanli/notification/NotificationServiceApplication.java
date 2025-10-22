package com.tarkhangurbanli.notification;

import com.tarkhangurbanli.notification.config.properties.AsyncProperties;
import com.tarkhangurbanli.notification.config.properties.MailProperties;
import com.tarkhangurbanli.notification.config.properties.RetryProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties({
        MailProperties.class,
        RetryProperties.class,
        AsyncProperties.class
})
public class NotificationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceApplication.class, args);
    }

}
