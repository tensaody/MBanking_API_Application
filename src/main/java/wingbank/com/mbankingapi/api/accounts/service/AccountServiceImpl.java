package wingbank.com.mbankingapi.api.accounts.service;


import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import wingbank.com.mbankingapi.api.accounts.Account;
import wingbank.com.mbankingapi.api.accounts.UserAccount;
import wingbank.com.mbankingapi.api.accounts.dto.CreateAccountDto;
import wingbank.com.mbankingapi.api.accounts.dto.ResponseAccountDto;
import wingbank.com.mbankingapi.api.accounts.dto.UpdateAccountDto;
import wingbank.com.mbankingapi.api.accounts.mapper.AccountMapStruct;
import wingbank.com.mbankingapi.api.accounts.repository.AccountRepository;
import wingbank.com.mbankingapi.api.accounttype.AccountType;
import wingbank.com.mbankingapi.api.accounttype.AccountTypeRepository;
import wingbank.com.mbankingapi.api.useraccount.repository.UserAccountRepository;
import wingbank.com.mbankingapi.exception.AccountExceptions;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final AccountMapStruct accountMapStruct;
    private final AccountTypeRepository accountTypeRepository;
    private final UserAccountRepository userAccountRepository;
    @Override
    public List<ResponseAccountDto> getAllAccounts() {
        List<Account> accounts = accountRepository.findAll();
        return accounts.stream().map(accountMapStruct::mapFromAccountToResponeAccountDto).collect(Collectors.toList());
    }
    @Override
    public ResponseAccountDto createNewAccount(CreateAccountDto createAccountDto) {
        Account accounts = new Account();
        accounts.setUuid(UUID.randomUUID().toString());
        accounts.setActNo(createAccountDto.actNo());
        accounts.setTransferLimit(createAccountDto.transferLimit());
        accounts.setPin(createAccountDto.pin());
        String accountTypeUuid = createAccountDto.accountTypeUuid();
        AccountType accountType = accountTypeRepository.findAccountTypeByUuid(accountTypeUuid).orElseThrow();
        accounts.setAccountType(accountType);
        accountRepository.save(accounts);
        return accountMapStruct.mapFromAccountToResponeAccountDto(accounts);
    }
    @Override
    public ResponseAccountDto updateAccountByUuid(String uuid, UpdateAccountDto updateAccountDto) {

        Optional<Account> account = accountRepository.findAccountByUuid(uuid);
        if(account.isEmpty()){
            throw  new AccountExceptions("account with this uuid"+uuid+ "isn't found, try again!!!");
        }
        account.get().setActNo(updateAccountDto.actNo());
        account.get().setTransferLimit(updateAccountDto.transferLimit());
        account.get().setPin(updateAccountDto.pin());
        accountRepository.save(account.get());
        return accountMapStruct.mapFromAccountToResponeAccountDto(account.get());
    }

    @Override
    public String deleteAccountByUuid(String uuid) {
        Optional<Account> account = accountRepository.findAccountByUuid(uuid);
        if(account.isEmpty()){
            throw new AccountExceptions("product with this uuid"+uuid+ "isn't found, try again!!!");
        }
        account.ifPresent(accountRepository::delete);
//        account.get().setUuid(null);
//        account.get().setActNo(null);
//        account.get().setTransferLimit(null);
//        account.get().setPin(null);
//        accountRepository.save(account.get());
        return uuid;
    }
}
