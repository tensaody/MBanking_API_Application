package wingbank.com.mbankingapi.api.transaction.dto;

import java.math.BigDecimal;

public record TransactionUpdateDto(
        Double amount,
        String remark
) {}
