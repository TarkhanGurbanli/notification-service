package com.tarkhangurbanli.notification.dto.request;

import jakarta.validation.constraints.NotBlank;

public record AttachmentDto(
        @NotBlank(message = "Attachment filename is required")
        String filename,

        @NotBlank(message = "Attachment content is required")
        String content, // Base64 encoded

        String contentType
) {
    public AttachmentDto {
        contentType = contentType != null ? contentType : "application/octet-stream";
    }
}
