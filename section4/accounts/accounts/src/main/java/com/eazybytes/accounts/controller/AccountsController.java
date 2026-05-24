package com.eazybytes.accounts.controller;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.dto.ResponseDto;
import com.eazybytes.accounts.service.IAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "CRUD Rest APIs for Account in EazyBank",
        description = "CRUD operations for Accounts"
)
@RestController
@RequestMapping(path = "/api/v2", produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
@Validated
public class AccountsController {

    private IAccountService IAccountService;

    // ------------------ CREATE ACCOUNT ------------------
    @Operation(
            summary = "Create Account REST API",
            description = "Creates a new Customer & Account in EazyBank"
    )
    @ApiResponse(responseCode = "201", description = "Account Successfully Created")
    @ApiResponse(responseCode = "400", description = "Invalid Input Data")
    @ApiResponse(responseCode = "500", description = "Internal Server Error")
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto) {
        IAccountService.createAccount(customerDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(AccountsConstants.STATUS_201, AccountsConstants.MESSAGE_201));
    }

    // ------------------ FETCH ACCOUNT ------------------
    @Operation(
            summary = "Fetch Account Details REST API",
            description = "Fetch Customer & Account details using mobile number"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Account Details Retrieved Successfully",
            content = @Content(schema = @Schema(implementation = CustomerDto.class))
    )
    @ApiResponse(responseCode = "404", description = "Customer Not Found")
    @ApiResponse(responseCode = "400", description = "Invalid Mobile Number")
    @GetMapping("/fetch")
    public ResponseEntity<CustomerDto> fetchAccountDetails(
            @RequestParam
            @Pattern(regexp = "^$|^[0-9]{10}$", message = "Mobile number must be 10 digits")
            String mobileNumber) {

        CustomerDto customerDto = IAccountService.fetchAccount(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(customerDto);
    }

    // ------------------ UPDATE ACCOUNT ------------------
    // ------------------ UPDATE ACCOUNT ------------------
    @Operation(
            summary = "Update Account Details REST API",
            description = "Updates Customer or Account information"
    )
    @ApiResponse(responseCode = "200", description = "Account Updated Successfully")
    @ApiResponse(responseCode = "417", description = "Update Failed")
    @ApiResponse(responseCode = "404", description = "Account Not Found")
    @ApiResponse(responseCode = "500", description = "Internal Server Error")
    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateAccountDetails(@RequestBody CustomerDto customerDto) {

        boolean isUpdated = IAccountService.updateAccount(customerDto);

        if (isUpdated) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(AccountsConstants.STATUS_200, AccountsConstants.MESSAGE_200));
        } else {
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED) // 417
                    .body(new ResponseDto(AccountsConstants.STATUS_417, AccountsConstants.MESSAGE_417_UPDATE));
        }
    }

    // ------------------ DELETE ACCOUNT ------------------
    @Operation(
            summary = "Delete Account REST API",
            description = "Deletes Account using mobile number"
    )
    @ApiResponse(responseCode = "200", description = "Account Deleted Successfully")
    @ApiResponse(responseCode = "417", description = "Delete Failed")
    @ApiResponse(responseCode = "404", description = "Account Not Found")
    @ApiResponse(responseCode = "400", description = "Invalid Mobile Number")
    @ApiResponse(responseCode = "500", description = "Internal Server Error")
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteAccountDetails(
            @RequestParam
            @Pattern(regexp = "^$|^[0-9]{10}$", message = "Mobile number must be 10 digits")
            String mobileNumber) {

        boolean isDeleted = IAccountService.deleteAccount(mobileNumber);

        if (isDeleted) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(AccountsConstants.STATUS_200, AccountsConstants.MESSAGE_200));
        } else {
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED) // 417
                    .body(new ResponseDto(AccountsConstants.STATUS_417, AccountsConstants.MESSAGE_417_DELETE));
        }
    }

}
