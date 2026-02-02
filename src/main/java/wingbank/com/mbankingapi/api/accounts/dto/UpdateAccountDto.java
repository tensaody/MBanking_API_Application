package wingbank.com.mbankingapi.api.accounts.dto;

public record UpdateAccountDto(
        String actNo,
        Double transferLimit,
        String pin
){}
