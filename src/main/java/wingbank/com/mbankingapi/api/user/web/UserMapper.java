package wingbank.com.mbankingapi.api.user.web;


import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import wingbank.com.mbankingapi.api.authority.web.UpdateUserDto;
import wingbank.com.mbankingapi.api.user.User;

import java.util.Optional;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto userToUserDto(User user);
    Iterable<UserDto> usersToUserDto(Iterable<User> users);
    User createUserDtoToUser(CreateUserDto createUserDto);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserDtoToUser(UpdateUserDto updateUserDto,  @MappingTarget User user);
}
