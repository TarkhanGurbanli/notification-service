package com.tarkhangurbanli.notification.exception;

import com.tarkhangurbanli.notification.exception.base.NotificationException;

public class AttachmentException extends NotificationException {

    public AttachmentException(String message) {
        super(message);
    }

    public AttachmentException(String message, Throwable cause) {
        super(message, cause);
    }

}
