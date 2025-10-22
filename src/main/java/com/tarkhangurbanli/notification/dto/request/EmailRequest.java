package com.tarkhangurbanli.notification.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;
import java.util.Map;

public record EmailRequest(
        @NotEmpty(message = "Recipients list cannot be empty")
        List<@Email(message = "Invalid email format") String> to,

        List<@Email(message = "Invalid email format") String> cc,

        List<@Email(message = "Invalid email format") String> bcc,

        @NotBlank(message = "Subject is required")
        String subject,

        @NotBlank(message = "Body is required")
        String body,

        Boolean isHtml,

        List<AttachmentDto> attachments,

        Map<String, Object> templateVariables
) {
    public EmailRequest {
        isHtml = isHtml != null ? isHtml : false;
        cc = cc != null ? cc : List.of();
        bcc = bcc != null ? bcc : List.of();
        attachments = attachments != null ? attachments : List.of();
        templateVariables = templateVariables != null ? templateVariables : Map.of();
    }
}
