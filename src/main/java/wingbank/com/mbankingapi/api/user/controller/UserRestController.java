package wingbank.com.mbankingapi.api.user.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import wingbank.com.mbankingapi.api.user.dto.UpdateUserDto;
import wingbank.com.mbankingapi.api.user.service.UserService;
import wingbank.com.mbankingapi.api.user.dto.CreateUserDto;
import wingbank.com.mbankingapi.api.user.dto.UserDto;
import wingbank.com.mbankingapi.basic.BaseApi;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Slf4j
public class UserRestController {

    private final UserService userService;

    @GetMapping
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
    @PreAuthorize("hasAnyRole('admin', 'super_admin')")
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
