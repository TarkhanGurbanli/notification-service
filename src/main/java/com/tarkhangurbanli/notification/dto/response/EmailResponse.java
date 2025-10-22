package com.tarkhangurbanli.notification.dto.response;

public record EmailResponse(
        boolean success,
        String message,
        String messageId,
        Long timestamp
) {
    public static EmailResponse success(String messageId) {
        return new EmailResponse(
                true,
                "Email sent successfully",
                messageId,
                System.currentTimeMillis()
        );
    }

    public static EmailResponse failure(String errorMessage) {
        return new EmailResponse(
                false,
                errorMessage,
                null,
                System.currentTimeMillis()
        );
    }
}
