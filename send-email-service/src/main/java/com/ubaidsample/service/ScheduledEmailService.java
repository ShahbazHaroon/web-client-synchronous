package com.ubaidsample.service;

import com.ubaidsample.dto.request.EmailRequestDTO;
import com.ubaidsample.dto.response.EmailResponseDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.Queue;

@Slf4j
@Service
@RequiredArgsConstructor
public class ScheduledEmailService {

    private final EmailService emailService;
    private final Queue<EmailRequestDTO> emailQueue = new LinkedList<>();

    public void scheduleEmail(EmailRequestDTO emailRequestDTO) {
        emailQueue.add(emailRequestDTO);
    }

    @Scheduled(fixedRate = 60000) // Runs every 60 seconds
    public void processScheduledEmails() {
        while (!emailQueue.isEmpty()) {
            EmailRequestDTO emailRequestDTO = emailQueue.poll();
            if (emailRequestDTO != null) {
                EmailResponseDTO response = emailService.sendEmail(emailRequestDTO);
                log.info("Scheduled Email Response: {}", response.getMessage());
            }
        }
    }
}