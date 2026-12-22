package com.davidjara.wallet.dto;

import jakarta.validation.constraints.*;

public record CreateAccountRequest(
        @NotBlank(message = "Owner is required")
        @Size(min = 1, max = 50, message = "Owner max 50 chars")
        @Pattern(regexp = "^[\\p{L} ]+$", message = "Only letters")
        String owner,

        @NotNull(message = "Balance is required")
        @PositiveOrZero(message = "Balance must be zero or greater")
        @Digits(integer = 10, fraction = 2, message = "Balance max 10 digits, and 2 decimals")
        Double balance) {
}
