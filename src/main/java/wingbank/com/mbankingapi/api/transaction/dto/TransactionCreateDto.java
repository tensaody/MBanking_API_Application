package wingbank.com.mbankingapi.api.transaction.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionCreateDto(
        @NotNull(message = "userAccount sender must be not null")
    String userAccNoSender,
    @NotNull(message = "user account reciever must be not null")
    String userAccNoReciever,
    @NotNull(message = "amount must be not null")
    Double amount,
    String remark,
    Boolean isPayment,
    String studentCardNo
){}
