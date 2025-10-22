package com.tarkhangurbanli.notification.controller;

import com.tarkhangurbanli.notification.dto.request.BatchEmailRequest;
import com.tarkhangurbanli.notification.dto.request.EmailRequest;
import com.tarkhangurbanli.notification.dto.request.TemplateEmailRequest;
import com.tarkhangurbanli.notification.dto.response.BatchEmailResponse;
import com.tarkhangurbanli.notification.dto.response.EmailResponse;
import com.tarkhangurbanli.notification.service.EmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/v1/notifications/email")
@Validated
@RequiredArgsConstructor
public class EmailController {

    private static final Logger log = LoggerFactory.getLogger(EmailController.class);

    private final EmailService emailService;

    /**
     * Sadə email göndərmək
     * POST /api/v1/notifications/email/send
     */
    @PostMapping("/send")
    public ResponseEntity<EmailResponse> sendEmail(@Valid @RequestBody EmailRequest request) {
        log.info("Received email send request for recipients: {}", request.to());
        EmailResponse response = emailService.sendEmail(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    /**
     * Template-based email göndərmək
     * POST /api/v1/notifications/email/send-template
     */
    @PostMapping("/send-template")
    public ResponseEntity<EmailResponse> sendTemplateEmail(
            @Valid @RequestBody TemplateEmailRequest request) {
        log.info("Received template email request: {}", request.templateName());
        EmailResponse response = emailService.sendTemplateEmail(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    /**
     * Async email göndərmək
     * POST /api/v1/notifications/email/send-async
     */
    @PostMapping("/send-async")
    public CompletableFuture<ResponseEntity<EmailResponse>> sendEmailAsync(
            @Valid @RequestBody EmailRequest request) {
        log.info("Received async email send request for recipients: {}", request.to());
        return emailService.sendEmailAsync(request)
                .thenApply(response -> ResponseEntity.status(HttpStatus.ACCEPTED).body(response));
    }

    /**
     * Batch email göndərmək
     * POST /api/v1/notifications/email/send-batch
     */
    @PostMapping("/send-batch")
    public ResponseEntity<BatchEmailResponse> sendBatchEmails(
            @Valid @RequestBody BatchEmailRequest request) {
        log.info("Received batch email request with {} emails", request.emails().size());
        BatchEmailResponse response = emailService.sendBatchEmails(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    /**
     * Async batch email göndərmək
     * POST /api/v1/notifications/email/send-batch-async
     */
    @PostMapping("/send-batch-async")
    public CompletableFuture<ResponseEntity<BatchEmailResponse>> sendBatchEmailsAsync(
            @Valid @RequestBody BatchEmailRequest request) {
        log.info("Received async batch email request with {} emails", request.emails().size());
        return emailService.sendBatchEmailsAsync(request)
                .thenApply(response -> ResponseEntity.status(HttpStatus.ACCEPTED).body(response));
    }

    /**
     * Health check endpoint
     * GET /api/v1/notifications/email/health
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Email notification service is running");
    }

}
