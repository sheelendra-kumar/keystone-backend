package com.zidio.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Standard API error response")
public class ErrorResponse {

    @Schema(description = "Indicates whether the request was successful")
    private boolean success;

    @Schema(description = "HTTP status code")
    private int status;

    @Schema(description = "Error message")
    private String message;

    @Schema(description = "Additional error data")
    private Object data;

    @Schema(description = "Time when the error occurred")
    private OffsetDateTime timestamp;

}