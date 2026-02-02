package wingbank.com.mbankingapi.api.transaction.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import wingbank.com.mbankingapi.api.accounts.Account;
import wingbank.com.mbankingapi.api.accounts.repository.AccountRepository;
import wingbank.com.mbankingapi.api.transaction.Transaction;
import wingbank.com.mbankingapi.api.transaction.dto.TransactionCreateDto;
import wingbank.com.mbankingapi.api.transaction.dto.TransactionResponseDto;
import wingbank.com.mbankingapi.api.transaction.dto.TransactionUpdateDto;
import wingbank.com.mbankingapi.api.transaction.mapper.TransactionMapStruct;
import wingbank.com.mbankingapi.api.transaction.repository.TransactionRepository;
import wingbank.com.mbankingapi.api.user.UserRepository;
import wingbank.com.mbankingapi.exception.TransactionExceptions;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService{
    private final TransactionMapStruct transactionMapStruct;
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    @Override
    public TransactionResponseDto createTransaction(TransactionCreateDto transactionCreateDto) {
        Transaction transaction = new Transaction();
        transaction.setUuid(UUID.randomUUID().toString());
        //Set<Account> accounts = new HashSet<>();
        String uuidSender = transactionCreateDto.userAccNoSender();
        Account account1 = accountRepository.findAccountByUuid(uuidSender).orElseThrow();
        //accounts.add(account1);
        transaction.setSender(account1);
        //Set<Account> accountSet = new HashSet<>();
        String uuidReciever = transactionCreateDto.userAccNoReciever();
        Account account2 = accountRepository.findAccountByUuid(uuidReciever).orElseThrow();
        //accounts.add(account2);
        transaction.setReceiver(account2);
        transaction.setAmount(transactionCreateDto.amount());
        transaction.setRemark(transactionCreateDto.remark());
        transaction.setIsPayment(transactionCreateDto.isPayment());
        transaction.setStudentCardNo(transactionCreateDto.studentCardNo());
        Double ac1 = account1.getTransferLimit();
        Double adto = transactionCreateDto.amount();
        if (ac1<adto){
            throw new RuntimeException("can't create this transaction, ");
        }
        account1.setTransferLimit(account1.getTransferLimit()-adto);
        account2.setTransferLimit(account2.getTransferLimit()+adto);
        transactionRepository.save(transaction);
        return transactionMapStruct.mapFromTransactionToTransactionResponseDto(transaction);
    }

    @Override
    public List<TransactionResponseDto> getAllTransactions() {
        List<Transaction>  transactions = transactionRepository.findAll();
        return transactions.stream().map(transaction -> transactionMapStruct.mapFromTransactionToTransactionResponseDto(transaction)).collect(Collectors.toList());
    }

    @Override
    public TransactionResponseDto updateTransaction(String uuid, TransactionUpdateDto transactionUpdateDto) {
        Optional<Transaction> transaction = transactionRepository.findByUuid(uuid);
        if (transaction.isEmpty()) {
            throw new TransactionExceptions("transaction with this uuid:"+uuid+"isn't found, try again!!!");
        }
        transaction.get().setAmount(transactionUpdateDto.amount());
        transaction.get().setRemark(transactionUpdateDto.remark());
        transactionRepository.save(transaction.get());
        return transactionMapStruct.mapFromTransactionToTransactionResponseDto(transaction.get());
    }

    @Override
    public String deleteTransactionByUuid(String uuid) {
        Optional<Transaction> transaction = transactionRepository.findByUuid(uuid);
        if (transaction.isEmpty()) {
            throw new TransactionExceptions("transaction with this uuid:"+uuid+"isn't found, try again!!!");
        }
        transaction.ifPresent(transactionRepository::delete);
        transactionRepository.save(transaction.get());
        return uuid;
    }
}
