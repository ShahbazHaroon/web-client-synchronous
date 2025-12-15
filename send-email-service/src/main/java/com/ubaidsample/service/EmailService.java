package com.ubaidsample.service;

import com.ubaidsample.dto.request.EmailRequestDTO;
import com.ubaidsample.dto.response.EmailResponseDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.io.IOException;
import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    // Injected template engine
    private final TemplateEngine templateEngine;

    public EmailResponseDTO sendEmail(EmailRequestDTO emailRequestDTO) {
        log.info("EmailService -> sendEmail() called");
        /*try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(emailRequestDTO.getSendToList().toArray(new String[0]));

            if (Objects.nonNull(emailRequestDTO.getCcToList()) && !emailRequestDTO.getCcToList().isEmpty()) {
                helper.setCc(emailRequestDTO.getCcToList().toArray(new String[0]));
            }

            if (Objects.nonNull(emailRequestDTO.getBccToList()) && !emailRequestDTO.getBccToList().isEmpty()) {
                helper.setBcc(emailRequestDTO.getBccToList().toArray(new String[0]));
            }

            helper.setSubject(emailRequestDTO.getSubject());

            // Using an HTML template instead of raw emailContent
            Context context = new Context();
            context.setVariable("content", emailRequestDTO.getEmailContent());
            String htmlContent = templateEngine.process("email-template", context);
            helper.setText(htmlContent, true);

            // Handling Attachments
            if (emailRequestDTO.getAttachments() != null) {
                for (var file : emailRequestDTO.getAttachments()) {
                    helper.addAttachment(Objects.requireNonNull(file.getOriginalFilename()),
                            new ByteArrayResource(file.getBytes()));
                }
            }

            mailSender.send(message);
            log.info("Email sent successfully to {}", emailRequestDTO.getSendToList());

            return EmailResponseDTO.builder()
                    .message("Email sent successfully")
                    .success(true)
                    .build();

        } catch (MessagingException | IOException e) {
            log.error("Error sending email: {}", e.getMessage());
            return EmailResponseDTO.builder()
                    .message("Error sending email: " + e.getMessage())
                    .success(false)
                    .build();
        }
    }*/
        /*try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(emailRequestDTO.getSendToList().toArray(new String[0]));

            if (!emailRequestDTO.getCcToList().isEmpty()) {
                helper.setCc(emailRequestDTO.getCcToList().toArray(new String[0]));
            }

            if (!emailRequestDTO.getBccToList().isEmpty()) {
                helper.setBcc(emailRequestDTO.getBccToList().toArray(new String[0]));
            }

            helper.setSubject(emailRequestDTO.getSubject());

            // Using an HTML template instead of raw emailContent
            Context context = new Context();
            context.setVariable("content", emailRequestDTO.getEmailContent());
            String htmlContent = templateEngine.process("email-template", context);
            helper.setText(htmlContent, true);

            // Handling Attachments
            if (!emailRequestDTO.getAttachments().isEmpty()) {
                for (var file : emailRequestDTO.getAttachments()) {
                    if (!file.isEmpty()) { // Avoid processing empty files
                        helper.addAttachment(Objects.requireNonNull(file.getOriginalFilename()),
                                new ByteArrayResource(file.getBytes()));
                    }
                }
            }

            mailSender.send(message);
            log.info("Email sent successfully to {}", emailRequestDTO.getSendToList());

            return EmailResponseDTO.builder()
                    .message("Email sent successfully")
                    .success(true)
                    .build();

        } catch (MessagingException | IOException e) {
            log.error("Error sending email: {}", e.getMessage());
            return EmailResponseDTO.builder()
                    .message("Error sending email: " + e.getMessage())
                    .success(false)
                    .build();
        }*/

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(emailRequestDTO.getSendToList().toArray(new String[0]));

            if (Objects.nonNull(emailRequestDTO.getCcToList()) && !emailRequestDTO.getCcToList().isEmpty()) {
                helper.setCc(emailRequestDTO.getCcToList().toArray(new String[0]));
            }

            if (Objects.nonNull(emailRequestDTO.getBccToList()) && !emailRequestDTO.getBccToList().isEmpty()) {
                helper.setBcc(emailRequestDTO.getBccToList().toArray(new String[0]));
            }

            helper.setSubject(emailRequestDTO.getSubject());

            // Using an HTML template
            Context context = new Context();
            context.setVariable("content", emailRequestDTO.getEmailContent());
            String htmlContent = templateEngine.process("email-template", context);
            helper.setText(htmlContent, true);

            // Handling Attachments with null & empty checks
            if (Objects.nonNull(emailRequestDTO.getAttachments()) && !emailRequestDTO.getAttachments().isEmpty()) {
                for (var file : emailRequestDTO.getAttachments()) {
                    if (!file.isEmpty()) { // Avoid processing empty files
                        helper.addAttachment(Objects.requireNonNull(file.getOriginalFilename()),
                                new ByteArrayResource(file.getBytes()));
                    }
                }
            }

            mailSender.send(message);
            log.info("Email sent successfully to {}", emailRequestDTO.getSendToList());

            return EmailResponseDTO.builder()
                    .message("Email sent successfully")
                    .success(true)
                    .build();

        } catch (MessagingException | IOException e) {
            log.error("Error sending email: {}", e.getMessage());
            return EmailResponseDTO.builder()
                    .message("Error sending email: " + e.getMessage())
                    .success(false)
                    .build();
        }
    }
}