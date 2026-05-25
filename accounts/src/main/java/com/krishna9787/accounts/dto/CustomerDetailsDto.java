package com.krishna9787.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Customer Details", description = "Schema to hold Accounts, Cards and Loans information")
public class CustomerDetailsDto {

    @Schema(description = "Name of the customer", example = "Krishna Mohanan")
    @NotEmpty(message = "Name can not be empty")
    @Size(min = 5, max = 30, message = "The length of the customer name should be between 5 and 30")
    private String name;

    @Schema(description = "Email of the customer", example = "abc@xyz.com")
    @NotEmpty(message = "Email can not be empty")
    @Email(message = "Email address needs to be valid")
    private String email;

    @Schema(description = "Mobile Number of the customer", example = "1234567890")
    @Pattern(regexp = "^$|[0-9]{10}", message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @Schema(description = "Account details of customer")
    private AccountsDto accountsDto;

    @Schema(description = "Card details of customer")
    private CardsDto cardsDto;

    @Schema(description = "Loan details of customer")
    private LoansDto loansDto;

}
