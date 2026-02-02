package wingbank.com.mbankingapi.api.transaction.dto;

import wingbank.com.mbankingapi.api.accounts.dto.ResponseAccountDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponseDto(
        String uuid,
        ResponseAccountDto sender,
        ResponseAccountDto receiver,
        Double amount,
        String remark,
        Boolean isPayment,
        String studentCardNo,
        LocalDateTime transactionAt
){}
