package wingbank.com.mbankingapi.api.accounts.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import wingbank.com.mbankingapi.api.accounts.dto.CreateAccountDto;
import wingbank.com.mbankingapi.api.accounts.dto.ResponseAccountDto;
import wingbank.com.mbankingapi.api.accounts.dto.UpdateAccountDto;

import java.util.List;

public interface AccountService {
    List<ResponseAccountDto> getAllAccounts();
    ResponseAccountDto createNewAccount(CreateAccountDto createAccountDto);
    ResponseAccountDto updateAccountByUuid(String uuid, UpdateAccountDto updateAccountDto);
    String deleteAccountByUuid(String uuid);
}
