package wingbank.com.mbankingapi.security.authService;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.*;
import wingbank.com.mbankingapi.api.user.web.CreateUserDto;
import wingbank.com.mbankingapi.basic.BaseApi;

import java.time.LocalDateTime;

@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@RestController
public class AuthController {
//    private final AuthServiceImpl authService;
//    @PostMapping("/register")
//    public BaseApi<?> register(@RequestBody CreateUserDto createUserDto) {
//        return BaseApi.builder()
//                .isSuccess(true)
//                .code(HttpStatus.OK.value())
//                .message("register new user successfully")
//                .timestamp(LocalDateTime.now())
//                .payload(authService.registerUser(createUserDto))
//                .build();
//    }
//    @PutMapping("/reset-password")
//    public BaseApi<?> resetPassword(@RequestBody ResetPasswordDto resetPasswordDto) {
//        return BaseApi.builder()
//                .isSuccess(true)
//                .code(HttpStatus.OK.value())
//                .message("reset user password susscessfully")
//                .timestamp(LocalDateTime.now())
//                .payload(authService.resetPassword(resetPasswordDto))
//                .build();
//    }
//    @PostMapping("/forget-password")
//    public BaseApi<?> forgetPassword(@RequestParam String email) {
//        return BaseApi.builder()
//                .isSuccess(true)
//                .code(HttpStatus.OK.value())
//                .message("check your email to forget your password")
//                .timestamp(LocalDateTime.now())
//                .payload(authService.forgotPassword(email))
//                .build();
//    }
}
