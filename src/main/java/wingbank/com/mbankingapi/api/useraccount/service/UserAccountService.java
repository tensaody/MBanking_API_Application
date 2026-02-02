package wingbank.com.mbankingapi.api.useraccount.service;

import wingbank.com.mbankingapi.api.useraccount.dto.UserAccountCreateDtos;
import wingbank.com.mbankingapi.api.useraccount.dto.UserAccountRespondDto;

import java.util.List;

public interface UserAccountService {
    UserAccountRespondDto createNewUserAccount(UserAccountCreateDtos userAccountCreateDtos);
    List<UserAccountRespondDto> getAllUserAccounts();
    String deleteUserAccount(String uuid);
}
