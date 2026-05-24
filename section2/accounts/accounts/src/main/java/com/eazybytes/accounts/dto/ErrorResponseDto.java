package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(
        name = "ErrorResponse",
        description = "Schema representing error details returned by the API"
)
public class ErrorResponseDto {

    @Schema(
            description = "API path where the error occurred",
            example = "/api/v1/accounts/fetch"
    )
    private String apiPath;

    @Schema(
            description = "HTTP status code of the error",
            example = "BAD_REQUEST"
    )
    private HttpStatus errorCode;

    @Schema(
            description = "Detailed description of the error",
            example = "Invalid mobile number format"
    )
    private String errorMessage;

    @Schema(
            description = "Timestamp when the error occurred",
            example = "2025-12-07T13:25:45"
    )
    private LocalDateTime errorTime;
}
