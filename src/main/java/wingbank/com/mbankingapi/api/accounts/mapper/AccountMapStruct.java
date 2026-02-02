package wingbank.com.mbankingapi.api.accounts.mapper;


import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;
import wingbank.com.mbankingapi.api.accounts.Account;
import wingbank.com.mbankingapi.api.accounts.dto.ResponseAccountDto;

@Mapper(componentModel = "spring")
public interface AccountMapStruct {
    ResponseAccountDto mapFromAccountToResponeAccountDto(Account account);
}
