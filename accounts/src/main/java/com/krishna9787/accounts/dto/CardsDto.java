package com.krishna9787.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(name = "Cards", description = "Schema to hold Card information")
public class CardsDto {

    @NotEmpty(message = "Mobile number cannot be empty")
    @Pattern(regexp = "^$|[0-9]{10}", message = "Mobile number should be 10 digits")
    @Schema(description = "Mobile Number of customer", example = "1234567899"

    )
    private String mobileNumber;

    @NotEmpty(message = "Card Number cannot be empty")
    @Pattern(regexp = "^$|[0-9]{12}", message = "Card number should be 12 digits")
    @Schema(description = "Card Number of customer", example = "123456789987")
    private String cardNumber;

    @NotEmpty(message = "Card Type cannot be empty")
    @Schema(description = "Cart type of customer", example = "Credit Card")
    private String cardType;

    @Positive(message = "Total Limit should be a positive number")
    @Schema(description = "Total amount limit available against a card", example = "100000")
    private int totalLimit;

    @PositiveOrZero(message = "Amount Used should be greater than or equal to Zero")
    @Schema(description = "Amount used be customer", example = "1000")
    private int amountUsed;

    @PositiveOrZero(message = "Available amount should be greater than or equal to Zero")
    @Schema(description = "Total available amount against a card", example = "100000")
    private int availableAmount;
}
