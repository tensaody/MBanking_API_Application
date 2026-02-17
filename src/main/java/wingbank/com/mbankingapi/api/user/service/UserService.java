package wingbank.com.mbankingapi.api.user.service;

import wingbank.com.mbankingapi.api.user.dto.UpdateUserDto;
import wingbank.com.mbankingapi.api.user.dto.CreateUserDto;
import wingbank.com.mbankingapi.api.user.dto.UserDto;

import java.util.List;

public interface UserService {

    //Iterable<UserDto> findAll();
    Iterable<UserDto> findAll();
    UserDto createNew (CreateUserDto createUserDto);
    void createdUserRoles (Integer userId, List<Integer> roleId);
    UserDto findById (Integer id);
    UserDto findByUuid (String uuid);
    String deleteByUuid(String uuid);
    void disableByUuid(String uuid);
    UserDto updateByUuid(String uuid, UpdateUserDto updateUserDto);
}
