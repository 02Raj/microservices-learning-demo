package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(
        name = "Customer",
        description = "Schema to hold Customer personal details and linked account information"
)
public class CustomerDto {

    @Schema(
            description = "Full name of the customer",
            example = "Divyansh Raj"
    )
    @NotEmpty(message = "Name cannot be null or empty")
    @Size(min = 5, max = 30, message = "Customer name must be between 5 and 30 characters")
    private String name;

    @Schema(
            description = "Valid email address of the customer",
            example = "test@example.com"
    )
    @Email(message = "Email address must be valid")
    @NotEmpty(message = "Email cannot be null or empty")
    private String email;

    @Schema(
            description = "Customer mobile number (10 digits only)",
            example = "9876543210"
    )
    @Pattern(
            regexp = "^$|^[0-9]{10}$",
            message = "Enter empty or 10 digit number only"
    )
    private String mobileNumber;

    @Schema(
            description = "Account details associated with the customer"
    )
    private AccountsDto accountsDto;
}
