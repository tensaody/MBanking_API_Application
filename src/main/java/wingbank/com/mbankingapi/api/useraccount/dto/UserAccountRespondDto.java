package wingbank.com.mbankingapi.api.useraccount.dto;

import wingbank.com.mbankingapi.api.accounts.dto.ResponseAccountDto;
import wingbank.com.mbankingapi.api.user.web.UserDto;

import java.time.LocalDateTime;
import java.util.Date;

public record UserAccountRespondDto(
        String uuid,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        UserDto user,
        ResponseAccountDto account
) {
}
