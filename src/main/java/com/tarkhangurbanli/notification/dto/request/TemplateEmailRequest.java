package com.tarkhangurbanli.notification.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;
import java.util.Map;

public record TemplateEmailRequest(
        @NotEmpty(message = "Recipients list cannot be empty")
        List<@Email(message = "Invalid email format") String> to,

        List<@Email(message = "Invalid email format") String> cc,

        List<@Email(message = "Invalid email format") String> bcc,

        @NotBlank(message = "Subject is required")
        String subject,

        @NotBlank(message = "Template name is required")
        String templateName,

        @NotEmpty(message = "Template variables are required")
        Map<String, Object> variables,

        List<AttachmentDto> attachments
) {
    public TemplateEmailRequest {
        cc = cc != null ? cc : List.of();
        bcc = bcc != null ? bcc : List.of();
        attachments = attachments != null ? attachments : List.of();
    }
}
