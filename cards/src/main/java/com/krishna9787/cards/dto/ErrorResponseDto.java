package com.krishna9787.cards.dto;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(name = "Error", description = "Schema to hold error information")
public class ErrorResponseDto {

    private String apiPath;
    private HttpStatus erroCode;
    private String errorMessage;
    private LocalDateTime errorTime;
}
