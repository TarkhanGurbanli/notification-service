package com.tarkhangurbanli.notification.dto.response;

import java.util.List;

public record BatchEmailResponse(
        int total,
        int successful,
        int failed,
        List<EmailResponse> results
) {
}
