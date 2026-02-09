package wingbank.com.mbankingapi.api.useraccount.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import wingbank.com.mbankingapi.api.accounts.Account;
import wingbank.com.mbankingapi.api.accounts.UserAccount;
import wingbank.com.mbankingapi.api.accounts.repository.AccountRepository;
import wingbank.com.mbankingapi.api.user.User;
import wingbank.com.mbankingapi.api.user.repository.UserRepository;
import wingbank.com.mbankingapi.api.useraccount.dto.UserAccountCreateDtos;
import wingbank.com.mbankingapi.api.useraccount.dto.UserAccountRespondDto;
import wingbank.com.mbankingapi.api.useraccount.mapper.UserAccountMapStruct;
import wingbank.com.mbankingapi.api.useraccount.repository.UserAccountRepository;
import wingbank.com.mbankingapi.exception.UserAccountExceptions;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserAccountServiceImpl implements UserAccountService{
    private final UserAccountMapStruct userAccountMapStruct;
    private final UserAccountRepository userAccountRepository;
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    @Override
    public UserAccountRespondDto createNewUserAccount(UserAccountCreateDtos userAccountCreateDtos) {
        UserAccount userAccount = new UserAccount();
        userAccount.setUuid(UUID.randomUUID().toString());
        userAccount.setCreatedAt(Date.from(Instant.now()));
        userAccount.setUpdatedAt(Date.from(Instant.now()));
        userAccount.setIsDisabled(userAccountCreateDtos.isDisabled());
        String userUuid = userAccountCreateDtos.userUuid();
        User user = userRepository.findByUuid(userUuid).orElseThrow();
        userAccount.setUser(user);
        String accountUuid = userAccountCreateDtos.accountUuid();
        Account account = accountRepository.findAccountByUuid(accountUuid).orElseThrow();
        userAccount.setAccount(account);

        userAccountRepository.save(userAccount);
        return userAccountMapStruct.mapFromUserAccountToUserAccountResponseDto(userAccount);
    }

    @Override
    public List<UserAccountRespondDto> getAllUserAccounts() {
        List<UserAccount> userAccounts = userAccountRepository.findAll();
        return userAccounts.stream().map(userAccountMapStruct::mapFromUserAccountToUserAccountResponseDto).collect(Collectors.toList());
    }

    @Override
    public String deleteUserAccount(String uuid) {
        Optional<UserAccount> userAccounts = userAccountRepository.findByUuid(uuid);
        if (userAccounts.isEmpty()){
            throw new UserAccountExceptions("uuser Account with this uuid:" + uuid + " not found");
        }
        userAccounts.ifPresent(userAccountRepository::delete);
        return uuid;
    }
}
