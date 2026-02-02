package wingbank.com.mbankingapi.api.user;

import jakarta.validation.Valid;
import wingbank.com.mbankingapi.api.authority.web.UpdateUserDto;
import wingbank.com.mbankingapi.api.user.web.CreateUserDto;
import wingbank.com.mbankingapi.api.user.web.UserDto;

import java.util.List;
import java.util.Optional;

public interface UserService {

    //Iterable<UserDto> findAll();
    Iterable<UserDto> findAll();
    UserDto createNew (CreateUserDto createUserDto);
    void createdUserRoles (Integer userId, List<Integer> roleId);
    UserDto findById (Integer id);
    UserDto findByUuid (String uuid);
    void deleteByUuid(String uuid);
    void disableByUuid(String uuid);
    UserDto updateByUuid(String uuid, UpdateUserDto updateUserDto);
}
