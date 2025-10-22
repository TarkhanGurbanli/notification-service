package com.tarkhangurbanli.notification.exception;

import com.tarkhangurbanli.notification.exception.base.NotificationException;

public class EmailSendException extends NotificationException {

    public EmailSendException(String message) {
        super(message);
    }

    public EmailSendException(String message, Throwable cause) {
        super(message, cause);
    }

}
