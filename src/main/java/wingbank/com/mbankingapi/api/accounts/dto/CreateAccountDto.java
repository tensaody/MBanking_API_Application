package wingbank.com.mbankingapi.api.accounts.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import wingbank.com.mbankingapi.api.accounttype.AccountType;

import java.util.Set;

public record CreateAccountDto(
        @NotBlank(message = "account number must be not blank")
        String actNo,
        @NotNull(message = "transfer money must be not null")
        Double transferLimit,
        @NotNull(message = "pin code must be not null")
        String pin,
        @NotNull(message = "accountTypeUuid must be not null")
        String accountTypeUuid
){}
