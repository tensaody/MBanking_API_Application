package wingbank.com.mbankingapi.api.user.web;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import wingbank.com.mbankingapi.annotation.DecryptRequest;
import wingbank.com.mbankingapi.annotation.EncryptResponse;
import wingbank.com.mbankingapi.api.authority.web.UpdateUserDto;
import wingbank.com.mbankingapi.api.user.UserService;
import wingbank.com.mbankingapi.basic.BaseApi;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Slf4j
public class UserRestController {

    private final UserService userService;

    @GetMapping
    @EncryptResponse
    public BaseApi<?> findAll() {
        var userDto = userService.findAll();
        //Iterable<UserDto> userDto = userService.findAll();
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("user have been found")
                .timestamp(LocalDateTime.now())
                .payload(userDto)
                .build();
    }
    @PostMapping
    @DecryptRequest
    @EncryptResponse
    public BaseApi<?> createNew(@Valid @RequestBody CreateUserDto createUserDto) {
        UserDto newUser = userService.createNew(createUserDto);
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("create new user successfully")
                .timestamp(LocalDateTime.now())
                .payload(newUser)
                .build();
    }
    @GetMapping("/{uuid}")
    public BaseApi<?> findByUuid(@PathVariable String uuid) {
        var userDto = userService.findByUuid(uuid);
        //Iterable<UserDto> userDto = userService.findAll();
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("user have been found")
                .timestamp(LocalDateTime.now())
                .payload(userDto)
                .build();
    }
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{uuid}")
    public void deleteByUuid(@PathVariable String uuid){
        userService.deleteByUuid(uuid);
    }

    @PutMapping("/{uuid}/disable")
    public void disableByUuid(@PathVariable String uuid){
        userService.disableByUuid(uuid);
    }

    @PutMapping("/{uuid}")
    public BaseApi<?> updateByUuid(@PathVariable String uuid, @Valid @RequestBody UpdateUserDto updateUserDto){
        UserDto updatedUser = userService.updateByUuid(uuid, updateUserDto);
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("user updated successfully!!!")
                .timestamp(LocalDateTime.now())
                .payload(updatedUser)
                .build();
    }
}
