package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(
        name = "Accounts",
        description = "Schema to hold customer account information"
)
public class AccountsDto {

    @Schema(
            description = "Customer Account Number (10 digits)",
            example = "1234567890"
    )
    @NotEmpty(message = "AccountNumber can not be empty")
    @Pattern(regexp = "^[0-9]{10}$", message = "AccountNumber must be 10 digits")
    private String accountNumber;

    @Schema(
            description = "Type of the account",
            example = "Savings"
    )
    @NotEmpty(message = "AccountType can not be null or empty")
    private String accountType;

    @Schema(
            description = "Address of the bank branch",
            example = "MG Road, Bengaluru"
    )
    @NotEmpty(message = "BranchAddress can not be null or empty")
    private String branchAddress;
}
