package wingbank.com.mbankingapi.api.useraccount.dto;

import java.util.Date;

public record UserAccountCreateDtos(
        Date createdAt,
        Date updatedAt,
        Boolean isDisabled,
        String userUuid,
        String accountUuid
) {
}
