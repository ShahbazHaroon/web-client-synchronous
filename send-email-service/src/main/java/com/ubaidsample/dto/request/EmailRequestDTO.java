package com.ubaidsample.dto.request;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailRequestDTO {

    private List<String> sendToList = new ArrayList<>();
    private List<String> ccToList = new ArrayList<>();
    private List<String> bccToList = new ArrayList<>();
    private String subject;
    private String emailContent;
    private List<MultipartFile> attachments = new ArrayList<>();
}