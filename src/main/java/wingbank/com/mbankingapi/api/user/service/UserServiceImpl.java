package wingbank.com.mbankingapi.api.user.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import wingbank.com.mbankingapi.api.authority.Role;
import wingbank.com.mbankingapi.api.user.dto.UpdateUserDto;
import wingbank.com.mbankingapi.api.user.User;
import wingbank.com.mbankingapi.api.user.repository.UserRepository;
import wingbank.com.mbankingapi.api.user.UserRole;
import wingbank.com.mbankingapi.api.user.repository.UserRoleRepository;
import wingbank.com.mbankingapi.api.user.dto.CreateUserDto;
import wingbank.com.mbankingapi.api.user.dto.UserDto;
import wingbank.com.mbankingapi.api.user.mapper.UserMapper;
import wingbank.com.mbankingapi.exception.UserExceptions;

import java.util.*;

@Transactional
@Service("userService")
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final UserRoleRepository userRoleRepository;
    //private final EntityManager entityManager;
    @Override
    public Iterable<UserDto> findAll() {
        Iterable<User> users = userRepository.findAll();
        return userMapper.usersToUserDto(users);
//        Iterable<User> users = userRepository.findAll();
//        users.forEach(user->log.info("User: {}",
//                user.getUserRoles().get(0).getRole().getName()));
//        return userMapper.usersToUserDto(users);
    }
    @Override
    public UserDto findById(Integer id) {
        User user = userRepository.findById(id).orElseThrow();
        System.out.println(user.getUserRoles());
        return userMapper.userToUserDto(user);
    }

    @Override
    public UserDto findByUuid(String uuid) {
        User user = userRepository.findByUuid(uuid).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND
                                    , String.format("User UUID: %s is not found",uuid)));
        return userMapper.userToUserDto(user);
    }

    @Override
    public UserDto createNew(CreateUserDto createUserDto) {
        User user = new User();
        user.setUuid(UUID.randomUUID().toString());
        user.setName(createUserDto.name());
        user.setGender(createUserDto.gender());
        user.setEmail(createUserDto.email());
        user.setPassword(createUserDto.password());
        user.setPhoneNumber(createUserDto.phoneNumber());
        user.setIsStudent(createUserDto.isStudent());
        user.setStudentCardNo(createUserDto.studentCardNo());
        user.setIsVerified(true);
        user.setIsDeleted(false);
        userRepository.save(user);
        return userMapper.userToUserDto(user);


//        User newUser = userMapper.createUserDtoToUser(createUserDto);
//        newUser.setUuid(UUID.randomUUID().toString());
//        newUser.setIsStudent(false);
//        newUser.setIsDeleted(false);
//        newUser.setIsVerified(true);
//
//        newUser = userRepository.save(newUser);
//
//        createdUserRoles(newUser.getId(), createUserDto.roleIds());
//        userRepository.refresh(newUser);
//
//        return findById(newUser.getId());
    }

    @Override
    public void createdUserRoles(Integer userId, List<Integer> roleIds) {
        //List<UserRole> userRoles = new ArrayList<>();
        roleIds.forEach(id->{
                UserRole userRole = UserRole.builder()
                        .user(User.builder().id(userId).build())
                        .role(Role.builder().id(id).build())
                        .build();
                userRoleRepository.save(userRole);
                userRoleRepository.refresh(userRole);
        });
        //userRoleRepository.saveAll(userRoles);
    }

    @Override
    public String deleteByUuid(String uuid) {
        Optional<User> user = userRepository.findByUuid(uuid);
        if (user.isEmpty()) {
            throw new UserExceptions("this user UUID, isn't found");
        }
        user.get().setIsDeleted(true);
        userRepository.save(user.get());
        return uuid;
//        if (userRepository.existsByUuid(uuid)){
//            userRepository.deleteByUuid(uuid);
//            return;
//        }
//        throw new ResponseStatusException(HttpStatus.NOT_FOUND
//                , String.format("User UUID: %s is not found",uuid));
    }

    @Override
    public void disableByUuid(String uuid) {
        userRepository.updateIsDeletedByUuid(true, uuid);
    }

    @Override
    public UserDto updateByUuid(String uuid, UpdateUserDto updateUserDto) {
        Optional<User> user = userRepository.findByUuid(uuid);
        if (user.isEmpty()){
            throw new UserExceptions("this user uuid is not found");
        }
        user.get().setName(updateUserDto.name());
        user.get().setPassword(updateUserDto.password());
        user.get().setPhoneNumber(updateUserDto.phoneNumber());
        user.get().setIsStudent(updateUserDto.isStudent());
        user.get().setStudentCardNo(updateUserDto.studentCardNo());
        userRepository.save(user.get());
        return userMapper.userToUserDto(user.get());
//        User user = userRepository.findByUuid(uuid)
//                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND
//                        , String.format("User UUID: %s is not found",uuid)));
//
//        userMapper.updateUserDtoToUser(updateUserDto, user);
//        userRoleRepository.deleteByUser(user);
//        createdUserRoles(user.getId(), updateUserDto.roleIds());
//
//        user.setUserRoles(userRoleRepository.findByUser(user));
//        userRepository.save(user);
//
//        return userMapper.userToUserDto(user);
    }
}
