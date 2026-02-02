package wingbank.com.mbankingapi.api.accounts.dto;

import wingbank.com.mbankingapi.api.accounttype.AccountType;

import java.util.Set;

public record CreateAccountDto(
        String actNo,
        Double transferLimit,
        String pin,
        String accountTypeUuid
){}
