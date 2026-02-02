package wingbank.com.mbankingapi.api.useraccount.mapper;


import org.mapstruct.Mapper;
import wingbank.com.mbankingapi.api.accounts.UserAccount;
import wingbank.com.mbankingapi.api.useraccount.dto.UserAccountRespondDto;

@Mapper(componentModel = "spring")
public interface UserAccountMapStruct {
    UserAccountRespondDto mapFromUserAccountToUserAccountResponseDto(UserAccount userAccount);
}
