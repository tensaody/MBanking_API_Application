package wingbank.com.mbankingapi.api.transaction.service;


import wingbank.com.mbankingapi.api.transaction.dto.TransactionCreateDto;
import wingbank.com.mbankingapi.api.transaction.dto.TransactionResponseDto;
import wingbank.com.mbankingapi.api.transaction.dto.TransactionUpdateDto;

import java.util.List;

public interface TransactionService {
    TransactionResponseDto createTransaction(TransactionCreateDto transactionCreateDto);
    List<TransactionResponseDto> getAllTransactions();
    TransactionResponseDto updateTransaction(String uuid, TransactionUpdateDto transactionUpdateDto);
    String deleteTransactionByUuid(String uuid);
}
