package wingbank.com.mbankingapi.api.accounts.dto;

import wingbank.com.mbankingapi.api.accounttype.AccountType;
import wingbank.com.mbankingapi.api.accounttype.AccountTypeDto;
import wingbank.com.mbankingapi.api.useraccount.dto.UserAccountRespondDto;

import java.util.Set;

public record ResponseAccountDto(
        String uuid,
        String actNo,
        Double transferLimit,
        String pin,
        AccountTypeDto accountTypeDto
){}
