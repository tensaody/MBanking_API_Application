package wingbank.com.mbankingapi.api.useraccount.dto;

import jakarta.validation.constraints.NotNull;

import java.util.Date;

public record UserAccountCreateDtos(
        Date createdAt,
        Date updatedAt,
        Boolean isDisabled,
        @NotNull(message = "user uuid must be not null")
        String userUuid,
        @NotNull(message = "account uuid must be not null")
        String accountUuid
) {
}
