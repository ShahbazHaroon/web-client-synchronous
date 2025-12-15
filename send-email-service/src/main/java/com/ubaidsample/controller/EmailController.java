package com.ubaidsample.controller;

import com.ubaidsample.dto.request.EmailRequestDTO;
import com.ubaidsample.dto.response.EmailResponseDTO;
import com.ubaidsample.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/emails")
@RequiredArgsConstructor
public class EmailController {

    private final EmailService emailService;

    @PostMapping(value = "/send", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
    public ResponseEntity<EmailResponseDTO> sendEmail(@ModelAttribute EmailRequestDTO emailRequestDTO) {
        log.info("EmailController -> sendEmail() called");
        return ResponseEntity.ok(emailService.sendEmail(emailRequestDTO));
    }
}