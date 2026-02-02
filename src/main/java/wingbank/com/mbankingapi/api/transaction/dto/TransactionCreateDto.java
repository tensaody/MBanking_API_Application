package wingbank.com.mbankingapi.api.transaction.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionCreateDto(
    String userAccNoSender,
    String userAccNoReciever,
    Double amount,
    String remark,
    Boolean isPayment,
    String studentCardNo
){}
