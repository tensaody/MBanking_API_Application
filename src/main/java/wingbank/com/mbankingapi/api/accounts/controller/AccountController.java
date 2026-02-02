package wingbank.com.mbankingapi.api.accounts.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import wingbank.com.mbankingapi.api.accounts.dto.CreateAccountDto;
import wingbank.com.mbankingapi.api.accounts.dto.UpdateAccountDto;
import wingbank.com.mbankingapi.api.accounts.repository.AccountRepository;
import wingbank.com.mbankingapi.api.accounts.service.AccountService;
import wingbank.com.mbankingapi.basic.BaseApi;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/accounts")
public class AccountController {
    private final AccountService accountService;
    @PostMapping()
    public BaseApi<?> createNewAccount(@Valid @RequestBody CreateAccountDto createAccountDto) {
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("create new account successfully")
                .timestamp(LocalDateTime.now())
                .payload(accountService.createNewAccount(createAccountDto))
                .build();
    }
    @GetMapping()
    public BaseApi<?> getAllAccounts() {
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("Get All Accounts successfully")
                .timestamp(LocalDateTime.now())
                .payload(accountService.getAllAccounts())
                .build();
    }
    @PatchMapping("/{uuid}")
    public BaseApi<?> updateAccount(@PathVariable String uuid, @RequestBody UpdateAccountDto updateAccountDto) {
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("updated product by uuid is successfully")
                .timestamp(LocalDateTime.now())
                .payload(accountService.updateAccountByUuid(uuid, updateAccountDto))
                .build();
    }
    @DeleteMapping("/{uuid}")
    public BaseApi<?> deleteAccount(@PathVariable String uuid) {
        return BaseApi.builder()
                .isSuccess(true)
                .code(HttpStatus.OK.value())
                .message("updated product by uuid is successfully")
                .timestamp(LocalDateTime.now())
                .payload(accountService.deleteAccountByUuid(uuid))
                .build();
    }
}
