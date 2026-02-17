package wingbank.com.mbankingapi.api.useraccount.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import wingbank.com.mbankingapi.annotation.EncryptResponse;
import wingbank.com.mbankingapi.api.useraccount.dto.UserAccountCreateDtos;
import wingbank.com.mbankingapi.api.useraccount.service.UserAccountService;
import wingbank.com.mbankingapi.basic.BaseApi;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/useraccounts")
public class UserAccountController {
    private final UserAccountService userAccountService;
    @PostMapping()
    public BaseApi<?> createNewUserAccount(@Valid @RequestBody UserAccountCreateDtos userAccountCreateDtos) {
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("create new Useraccount successfully")
                .timestamp(LocalDateTime.now())
                .payload(userAccountService.createNewUserAccount(userAccountCreateDtos))
                .build();
    }
    @GetMapping()
    @EncryptResponse
    public BaseApi<?>
    getAllUserAccounts(){
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("create new Useraccount successfully")
                .timestamp(LocalDateTime.now())
                .payload(userAccountService.getAllUserAccounts())
                .build();
    }
    @DeleteMapping("/{uuid}")
    public BaseApi<?> deleteUserAccountByUuid(@PathVariable String uuid){
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("delete Useraccount successfully")
                .timestamp(LocalDateTime.now())
                .payload(userAccountService.deleteUserAccount(uuid))
                .build();
    }
}
