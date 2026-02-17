package wingbank.com.mbankingapi.api.user.mapper;


import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import wingbank.com.mbankingapi.api.user.dto.UpdateUserDto;
import wingbank.com.mbankingapi.api.user.User;
import wingbank.com.mbankingapi.api.user.dto.CreateUserDto;
import wingbank.com.mbankingapi.api.user.dto.UserDto;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto userToUserDto(User user);
    Iterable<UserDto> usersToUserDto(Iterable<User> users);
    User createUserDtoToUser(CreateUserDto createUserDto);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserDtoToUser(UpdateUserDto updateUserDto,  @MappingTarget User user);
}
