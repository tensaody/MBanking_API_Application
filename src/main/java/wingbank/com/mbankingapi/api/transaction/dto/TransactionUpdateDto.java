package wingbank.com.mbankingapi.api.transaction.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record TransactionUpdateDto(
        @NotNull(message = "amount must be not null")
        Double amount,
        String remark
) {}
