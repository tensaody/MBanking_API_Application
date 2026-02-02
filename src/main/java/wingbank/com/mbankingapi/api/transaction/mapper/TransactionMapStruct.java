package wingbank.com.mbankingapi.api.transaction.mapper;


import org.mapstruct.Mapper;
import wingbank.com.mbankingapi.api.transaction.Transaction;
import wingbank.com.mbankingapi.api.transaction.dto.TransactionResponseDto;

@Mapper(componentModel = "spring")
public interface TransactionMapStruct {
    TransactionResponseDto mapFromTransactionToTransactionResponseDto(Transaction transaction);
}
