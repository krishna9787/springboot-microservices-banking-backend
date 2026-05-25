package com.krishna9787.accounts.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoansDto {

    @NotEmpty(message = "Please enter mobile number")
    @Pattern(regexp = "^$|[0-9]{10}", message = "Mobile Number must be 10 digits")
    private String mobileNumber;

    @NotEmpty(message = "Loan number cannot be empty")
    @Pattern(regexp = "(^$|[0-9]{12})", message = "Loan Number must be 12 digits")
    private String loanNumber;

    @NotEmpty(message = "Loan Type cannot be empty")
    private String loanType;

    @Positive(message = "Loan Amount should be greater than 0")
    private int totalLoan;

    @PositiveOrZero(message = "Amount Paid should be greater than or equal to 0")
    private int amountPaid;

    @PositiveOrZero(message = "Outstanding Amount should be greater than or euqal to 0")
    private int outstandingAmount;
}
