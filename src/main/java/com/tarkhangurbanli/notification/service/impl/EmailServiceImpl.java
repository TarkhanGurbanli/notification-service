package com.tarkhangurbanli.notification.service.impl;

import com.tarkhangurbanli.notification.config.properties.MailProperties;
import com.tarkhangurbanli.notification.config.properties.RetryProperties;
import com.tarkhangurbanli.notification.dto.request.AttachmentDto;
import com.tarkhangurbanli.notification.dto.request.BatchEmailRequest;
import com.tarkhangurbanli.notification.dto.request.EmailRequest;
import com.tarkhangurbanli.notification.dto.request.TemplateEmailRequest;
import com.tarkhangurbanli.notification.dto.response.BatchEmailResponse;
import com.tarkhangurbanli.notification.dto.response.EmailResponse;
import com.tarkhangurbanli.notification.exception.AttachmentException;
import com.tarkhangurbanli.notification.exception.EmailSendException;
import com.tarkhangurbanli.notification.exception.TemplateRenderException;
import com.tarkhangurbanli.notification.service.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailServiceImpl.class);

    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;
    private final MailProperties mailProperties;
    private final RetryProperties retryProperties;

    // Sadə email göndərmə
    @Override
    public EmailResponse sendEmail(EmailRequest request) {

        log.info("Sending email to {}", request.to());
        try {

            MimeMessage message = createMimeMessage(request);
            sendWithRetry(message);

            String messageId = UUID.randomUUID().toString();
            log.info("Email sent successfully with ID: {}", messageId);
            return EmailResponse.success(messageId);

        } catch (Exception e) {
            log.error("Failed to send email: {}", e.getMessage(), e);
            throw new EmailSendException("Failed to send email", e);
        }
    }

    // Template-based email göndərmə
    @Override
    public EmailResponse sendTemplateEmail(TemplateEmailRequest request) {
        log.info("Sending template email '{}' to: {}", request.templateName(), request.to());

        try {
            String htmlContent = renderTemplate(request.templateName(), request.variables());

            EmailRequest emailRequest = new EmailRequest(
                    request.to(),
                    request.cc(),
                    request.bcc(),
                    request.subject(),
                    htmlContent,
                    true,
                    request.attachments(),
                    null
            );

            return sendEmail(emailRequest);
        } catch (TemplateRenderException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to send template email: {}", e.getMessage(), e);
            throw new EmailSendException("Failed to send template email", e);
        }
    }

    // Async email göndərmə
    @Override
    @Async("emailTaskExecutor")
    public CompletableFuture<EmailResponse> sendEmailAsync(EmailRequest request) {
        log.info("Sending email asynchronously to: {}", request.to());
        return CompletableFuture.completedFuture(sendEmail(request));    }

    // Batch email göndərmə
    @Override
    public BatchEmailResponse sendBatchEmails(BatchEmailRequest request) {
        log.info("Sending batch of {} emails", request.emails().size());

        List<EmailResponse> results = new ArrayList<>();
        int successful = 0;
        int failed = 0;

        for (EmailRequest email : request.emails()) {
            try {
                EmailResponse response = sendEmail(email);
                results.add(response);
                if (response.success()) {
                    successful++;
                } else {
                    failed++;
                }
            } catch (Exception e) {
                log.error("Failed to send batch email: {}", e.getMessage());
                results.add(EmailResponse.failure(e.getMessage()));
                failed++;
            }
        }

        return new BatchEmailResponse(request.emails().size(), successful, failed, results);
    }

    // Async batch email göndərmə
    @Override
    @Async("emailTaskExecutor")
    public CompletableFuture<BatchEmailResponse> sendBatchEmailsAsync(BatchEmailRequest request) {
        log.info("Sending batch emails asynchronously");

        List<CompletableFuture<EmailResponse>> futures = request.emails().stream()
                .map(this::sendEmailAsync)
                .toList();

        return CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]))
                .thenApply(v -> {
                    List<EmailResponse> results = futures.stream()
                            .map(CompletableFuture::join)
                            .toList();

                    int successful = (int) results.stream().filter(EmailResponse::success).count();
                    int failed = results.size() - successful;

                    return new BatchEmailResponse(results.size(), successful, failed, results);
                });
    }

    // MimeMessage yaratmaq
    private MimeMessage createMimeMessage(EmailRequest request) throws MessagingException, UnsupportedEncodingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(
                message,
                !request.attachments().isEmpty(),
                StandardCharsets.UTF_8.name()
        );

        // From
        helper.setFrom(mailProperties.from(), mailProperties.fromName());

        // To
        helper.setTo(request.to().toArray(new String[0]));

        // CC
        if (!request.cc().isEmpty()) {
            helper.setCc(request.cc().toArray(new String[0]));
        }

        // BCC
        if (!request.bcc().isEmpty()) {
            helper.setBcc(request.bcc().toArray(new String[0]));
        }

        // Subject
        helper.setSubject(request.subject());

        // Body
        helper.setText(request.body(), request.isHtml());

        // Attachments
        for (AttachmentDto attachment : request.attachments()) {
            addAttachment(helper, attachment);
        }

        return message;

    }

    private void addAttachment(MimeMessageHelper helper, AttachmentDto attachment) {
        try {
            byte[] decodedBytes = Base64.getDecoder().decode(attachment.content());
            ByteArrayResource resource = new ByteArrayResource(decodedBytes);
            helper.addAttachment(attachment.filename(), resource, attachment.contentType());
        } catch (Exception e) {
            throw new AttachmentException("Failed to add attachment: " + attachment.filename(), e);
        }
    }

    // Template render etmək
    private String renderTemplate(String templateName, Map<String, Object> variables) {
        try {
            Context context = new Context();
            context.setVariables(variables);
            return templateEngine.process(templateName, context);
        } catch (Exception e) {
            throw new TemplateRenderException(
                    "Failed to render template: " + templateName, e
            );
        }
    }

    // Retry mexanizmi ilə göndərmək
    private void sendWithRetry(MimeMessage message) {
        int attempts = 0;
        Exception lastException = null;

        while (attempts < retryProperties.maxAttempts()) {
            try {
                mailSender.send(message);
                return;
            } catch (Exception e) {
                lastException = e;
                attempts++;
                log.warn("Email send attempt {} failed: {}", attempts, e.getMessage());

                if (attempts < retryProperties.maxAttempts()) {
                    try {
                        Thread.sleep(retryProperties.delay() * attempts);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new EmailSendException("Email send interrupted", ie);
                    }
                }
            }
        }

        throw new EmailSendException(
                "Failed to send email after " + attempts + " attempts",
                lastException
        );
    }
}
