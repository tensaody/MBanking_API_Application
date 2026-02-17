package wingbank.com.mbankingapi.api.accounts.dto;

import jakarta.validation.constraints.NotNull;

public record UpdateAccountDto(
        @NotNull(message = "accNo must be not null")
        String actNo,
        @NotNull(message = "transfer money must be not null")
        Double transferLimit,
        @NotNull(message = "pin code must be not null")
        String pin
){}
