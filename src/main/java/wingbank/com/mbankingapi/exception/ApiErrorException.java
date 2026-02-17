package wingbank.com.mbankingapi.exception;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.Date;
@Builder
public record ApiErrorException(
        String status,
        LocalDateTime timeStamp,
        String errorMessage
) {
}
