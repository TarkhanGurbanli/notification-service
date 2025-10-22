package com.tarkhangurbanli.notification.dto.request;

import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record BatchEmailRequest(
        @NotEmpty(message = "Email requests list cannot be empty")
        List<EmailRequest> emails
) {
}
