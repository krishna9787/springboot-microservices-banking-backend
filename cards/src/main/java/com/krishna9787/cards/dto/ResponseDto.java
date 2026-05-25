package com.krishna9787.cards.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(name = "Response", description = "Schema to hold response information")
public class ResponseDto {
    public String statusCode;

    public String statusMessage;
}
