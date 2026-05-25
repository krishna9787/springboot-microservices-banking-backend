package com.krishna9787.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "Accounts", description = "Schema to hold Account information")
public class AccountsDto {

    private Long customerId;

    @NotEmpty(message = "Account number cannot be null or empty")
    @Pattern(regexp = "$|[0-9]{10}", message = "Account Number should be 10 digit")
    private Long accountNumber;

    @NotEmpty(message = "Account Type cannot be empty")
    private String accountType;

    @NotEmpty(message = "Branch Address cannot be empty")
    private String branchAddress;
}
