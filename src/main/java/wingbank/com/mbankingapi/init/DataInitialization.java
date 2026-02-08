package wingbank.com.mbankingapi.init;


import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import wingbank.com.mbankingapi.api.accounttype.AccountType;
import wingbank.com.mbankingapi.api.authority.Authority;
import wingbank.com.mbankingapi.api.authority.AuthorityRepository;
import wingbank.com.mbankingapi.api.authority.Role;
import wingbank.com.mbankingapi.api.authority.RoleRepository;
import wingbank.com.mbankingapi.api.authority.web.AccountTypeRepositoryyyyy;
import wingbank.com.mbankingapi.api.user.User;
import wingbank.com.mbankingapi.api.user.UserRepository;
import wingbank.com.mbankingapi.api.user.UserRole;
import wingbank.com.mbankingapi.api.user.UserRoleRepository;

import java.util.List;
import java.util.UUID;
@Component
@RequiredArgsConstructor
public class DataInitialization {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final AuthorityRepository authorityRepository;
    private final UserRoleRepository userRoleRepository;
    private final AccountTypeRepositoryyyyy accountTypeRepository;
//
//    @PostConstruct
//    public void init(){
//                Authority userRead = Authority.builder().name("user:read").build();
//                Authority userWrite =  Authority.builder().name("user:write").build();
//                Authority userDelete =  Authority.builder().name("user:delete").build();
//                Authority userUpdate =  Authority.builder().name("user:update").build();
//
//                Authority accountRead = Authority.builder().name("account:read").build();
//                Authority accountWrite = Authority.builder().name("account:write").build();
//                Authority accountDelete = Authority.builder().name("account:delete").build();
//                Authority accountUpdate = Authority.builder().name("account:update").build();
//
//                Authority transactionRead = Authority.builder().name("transaction:read").build();
//                Authority transactionWrite = Authority.builder().name("transaction:write").build();
//                Authority transactionDelete = Authority.builder().name("transaction:delete").build();
//                Authority transactionUpdate = Authority.builder().name("transaction:update").build();
//
//                List<Authority> authorities = List.of(
//                   userRead, userWrite, userDelete, userUpdate,
//                   accountRead, accountWrite, accountDelete, accountUpdate,
//                   transactionRead, transactionWrite, transactionDelete, transactionUpdate
//                );
//                authorityRepository.saveAll(authorities);
//
//
//         Role roleAdmin= Role.builder()
//                .name("ADMIN")
//                .authorities(authorities)
//                .build();
//         Role roleManager = Role.builder()
//                        .name("MANAGER")
//                        .authorities(
//                                List.of(
//                                        userRead, userDelete, userUpdate,
//                                        accountRead, accountDelete, accountUpdate,
//                                        transactionRead, transactionDelete, transactionUpdate
//                                )
//                        )
//                        .build();
//         Role roleCustomer = Role.builder()
//                        .name("CUSTOMER")
//                        .authorities(
//                                List.of(
//                                        userRead, userWrite, userUpdate,
//                                        accountRead, accountWrite, accountUpdate,
//                                        transactionRead, transactionWrite
//                                )
//                        )
//                        .build();
//
//        List<Role> roles = List.of(
//            roleAdmin, roleManager, roleCustomer
//        );
//        roleRepository.saveAll(roles);
//
////**********************************************add account type into table account type
//        AccountType payRollAccount = AccountType.builder()
//                .name("PAY ROLL")
//                .build();
//        AccountType savingAccount = AccountType.builder()
//                .name("SAVING ACCOUNT")
//                .build();
//        List<AccountType> accountTypes = List.of(payRollAccount, savingAccount);
//        accountTypeRepository.saveAll(accountTypes);
////**********************************************add account type into table account type
//
//        User user = User.builder()
//                .uuid(UUID.randomUUID().toString())
//                .name("Administrator")
//                .email("tensaody@gmail.com")
//                .gender("Male")
//                .phoneNumber("092434297")
//                .isStudent(false)
//                .isVerified(true)
//                .isDeleted(false)
//                .isStudent(false)
//                //.userRoles(List.of(userRoleAdmin))
//                .build();
//
//        userRepository.save(user);
//
//        UserRole userRoleAdmin = UserRole.builder()
//                .user(user)
//                .role(roleAdmin)
//                .build();
//        UserRole userRoleManager = UserRole.builder()
//                .user(user)
//                .role(roleManager)
//                .build();
//        userRoleRepository.save(userRoleAdmin);
//        userRoleRepository.save(userRoleManager);
//    }
}
