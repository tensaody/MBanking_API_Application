package wingbank.com.mbankingapi.api.useraccount.dto;

import wingbank.com.mbankingapi.api.accounts.dto.ResponseAccountDto;
import wingbank.com.mbankingapi.api.user.dto.UserDto;

import java.util.Date;

public record UserAccountRespondDto(
        String uuid,
        Date createdAt,
        Date updatedAt,
        UserDto user,
        ResponseAccountDto account
) {
}
