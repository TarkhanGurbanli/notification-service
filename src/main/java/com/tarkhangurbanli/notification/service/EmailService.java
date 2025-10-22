package com.tarkhangurbanli.notification.service;

import com.tarkhangurbanli.notification.dto.request.BatchEmailRequest;
import com.tarkhangurbanli.notification.dto.request.EmailRequest;
import com.tarkhangurbanli.notification.dto.request.TemplateEmailRequest;
import com.tarkhangurbanli.notification.dto.response.BatchEmailResponse;
import com.tarkhangurbanli.notification.dto.response.EmailResponse;

import java.util.concurrent.CompletableFuture;

public interface EmailService {
    EmailResponse sendEmail(EmailRequest request);

    EmailResponse sendTemplateEmail(TemplateEmailRequest request);

    CompletableFuture<EmailResponse> sendEmailAsync(EmailRequest request);

    BatchEmailResponse sendBatchEmails(BatchEmailRequest request);

    CompletableFuture<BatchEmailResponse> sendBatchEmailsAsync(BatchEmailRequest request);
}
