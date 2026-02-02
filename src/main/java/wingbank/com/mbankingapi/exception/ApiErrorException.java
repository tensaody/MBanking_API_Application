package wingbank.com.mbankingapi.exception;

import lombok.Builder;

import java.util.Date;
@Builder
public record ApiErrorException(
        String status,
        Date timeStamp,
        String errorMessage
) {
}
