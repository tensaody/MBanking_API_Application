package wingbank.com.mbankingapi.api.user;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import wingbank.com.mbankingapi.api.authority.Role;
import wingbank.com.mbankingapi.api.authority.web.UpdateUserDto;
import wingbank.com.mbankingapi.api.user.web.CreateUserDto;
import wingbank.com.mbankingapi.api.user.web.UserDto;
import wingbank.com.mbankingapi.api.user.web.UserMapper;

import java.util.*;
import java.util.stream.Collectors;

@Transactional
@Service("userService")
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final UserRoleRepository userRoleRepository;
    //private final EntityManager entityManager;
    @Override
    public Iterable<UserDto> findAll() {
        Iterable<User> users = userRepository.findAll();
        //log.info("User: {}", users);
        users.forEach(user->log.info("User: {}",
                user.getUserRoles().get(0).getRole().getName()));
        //List<User> userss = StreamSupport.stream(users.spliterator(), true)
                //.collect(Collectors.toList());

        //List<UserDto> userDto = new ArrayList<>();
//        for (User user : users) {
//            userDto.add(UserDto.builder()
//                            .uuid(user.getUuid())
//                            .name(user.getName())
//                            .gender(user.getGender())
//                            .email(user.getEmail())
//                            .phoneNumber(user.getPhoneNumber())
//                            .isStudent(user.getIsStudent())
//                            .studentCardNo(user.getStudentCardNo())
//                            .build());
//        }
        return userMapper.usersToUserDto(users);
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
        User newUser = userMapper.createUserDtoToUser(createUserDto);
        newUser.setUuid(UUID.randomUUID().toString());
        newUser.setIsStudent(false);
        newUser.setIsDeleted(false);
        newUser.setIsVerified(true);

        newUser = userRepository.save(newUser);

        createdUserRoles(newUser.getId(), createUserDto.roleIds());
        userRepository.refresh(newUser);
//        System.out.println(newUser.getId());
//        User insertedUser = userRepository.findById(savedUser.getId()).orElseThrow();
//        System.out.println(insertedUser.getUserRoles());
        //List<UserRole> userRoles = new ArrayList<>();


        //User savedUser = userRepository.findById(newUser.getId()).orElseThrow();

//        UserRole userRoleCustomer = UserRole.builder()
//                .user(newUser)
//                .role(Role.builder().id(24).build())
//                .build();
        //userRoleRepository.save(userRoleCustomer);
        return findById(newUser.getId());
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
    public void deleteByUuid(String uuid) {
        if (userRepository.existsByUuid(uuid)){
            userRepository.deleteByUuid(uuid);
            return;
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND
                , String.format("User UUID: %s is not found",uuid));
    }

    @Override
    public void disableByUuid(String uuid) {
        userRepository.updateIsDeletedByUuid(true, uuid);
    }

    @Override
    public UserDto updateByUuid(String uuid, UpdateUserDto updateUserDto) {
        User user = userRepository.findByUuid(uuid)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND
                        , String.format("User UUID: %s is not found",uuid)));
//        user.setName(updateUserDto.name());
//        user.setGender(updateUserDto.gender());
//        user.setIsStudent(updateUserDto.isStudent());
//        user.setStudentCardNo(updateUserDto.studentCardNo());

        //userRoleRepository.delete(UserRole.builder().user(user).build());

        userMapper.updateUserDtoToUser(updateUserDto, user);
        //List<UserRole> userRoles = userRoleRepository.findByUser(user);
        //int size = userRoles.size();
        userRoleRepository.deleteByUser(user);
        createdUserRoles(user.getId(), updateUserDto.roleIds());

//        userRoles= userRoles.stream().filter(userRole ->
//                {
//                   if (updateUserDto.roleIds().size() <= size&& !updateUserDto.roleIds().contains(
//                           userRole.getRole().getId())){
//                       userRoleRepository.delete(userRole);
//                       //userRoleRepository.refresh(userRole);
//                       return false;
//                   }
//                   userRoleRepository.save(userRole);
//                   return true;
//                }).collect(Collectors.toList());

        //userRoles.forEach(userRole -> System.out.println(userRole.getRole().getId()));
//        userRoles.forEach(userRole -> {
//
//            userRoleRepository.save(userRole);
//            userRoleRepository.refresh(userRole);
//        });
        //userRoleRepository.saveAll(userRoles);
//        updateUserDto.roleIds().forEach(id->{
//            UserRole userRole = UserRole.builder()
//                    .user(user)
//                    .role(Role.builder().id(id).build())
//                    .build();
//            userRoleRepository.save(userRole);
//            //userRoleRepository.refresh(userRole);
//        });
        //user.setUserRoles(userRoles);
        user.setUserRoles(userRoleRepository.findByUser(user));
        userRepository.save(user);
        //userRepository.refresh(user);
        return userMapper.userToUserDto(user);
//        userMapper.updateUserDtoToUser(updateUserDto, user);
//        return userMapper.userToUserDto(user);

        //return userMapper.userToUserDto(user);
    }
}
