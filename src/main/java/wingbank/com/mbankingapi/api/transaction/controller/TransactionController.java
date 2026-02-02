package wingbank.com.mbankingapi.api.transaction.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import wingbank.com.mbankingapi.api.transaction.Transaction;
import wingbank.com.mbankingapi.api.transaction.dto.TransactionCreateDto;
import wingbank.com.mbankingapi.api.transaction.dto.TransactionUpdateDto;
import wingbank.com.mbankingapi.api.transaction.repository.TransactionRepository;
import wingbank.com.mbankingapi.api.transaction.service.TransactionService;
import wingbank.com.mbankingapi.basic.BaseApi;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/transaction")
public class TransactionController{
    private final TransactionService transactionService;
    @PostMapping()
    public BaseApi<?> createTransaction(@Valid @RequestBody TransactionCreateDto transactionCreateDto){
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("create new Transaction successfully")
                .timestamp(LocalDateTime.now())
                .payload(transactionService.createTransaction(transactionCreateDto))
                .build();
    }
    @GetMapping()
    public BaseApi<?> getTransaction(){
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("get all Transaction successfully")
                .timestamp(LocalDateTime.now())
                .payload(transactionService.getAllTransactions())
                .build();
    }
    @PutMapping("/{uuid}")
    public BaseApi<?> updateTransactionByUuid(@PathVariable String uuid, @Valid @RequestBody TransactionUpdateDto transactionUpdateDto){
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("updated Transaction successfully")
                .timestamp(LocalDateTime.now())
                .payload(transactionService.updateTransaction(uuid,transactionUpdateDto))
                .build();
    }
    @DeleteMapping("/{uuid}")
    public BaseApi<?> deleteTransactionByUuid(@PathVariable String uuid){
        //check if the user is existing

        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("delete Transaction successfully")
                .timestamp(LocalDateTime.now())
                .payload(transactionService.deleteTransactionByUuid(uuid))
                .build();
    }
}
