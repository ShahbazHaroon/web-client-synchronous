package com.ubaidsample.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailResponseDTO {

    private String message;
    private boolean success;
}