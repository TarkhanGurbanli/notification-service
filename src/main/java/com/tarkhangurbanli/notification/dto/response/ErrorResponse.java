package com.tarkhangurbanli.notification.dto.response;

public record ErrorResponse(
        int status,
        String error,
        String message,
        String path,
        Long timestamp
) {
    public static ErrorResponse of(int status, String error, String message, String path) {
        return new ErrorResponse(status, error, message, path, System.currentTimeMillis());
    }
}
