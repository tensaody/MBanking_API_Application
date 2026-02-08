package wingbank.com.mbankingapi.security.authService;

import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import org.apache.http.HttpStatus;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import wingbank.com.mbankingapi.api.user.User;
import wingbank.com.mbankingapi.api.user.UserRepository;
import wingbank.com.mbankingapi.api.user.web.CreateUserDto;
import wingbank.com.mbankingapi.api.user.web.UserDto;
import wingbank.com.mbankingapi.api.user.web.UserMapper;
import wingbank.com.mbankingapi.security.keycloak.KeycloakConfigure;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl{
//    private final Keycloak keycloak;
//    private final UserRepository userRepository;
//    private final UserMapper userMapper;
//    @Value("${keycloak.main-realm}")
//    private String realm;
//    public UserDto registerUser(CreateUserDto createUserDto){
//        //create user inside the keycloak
//        UserRepresentation user = new UserRepresentation();
//        user.setFirstName(createUserDto.name());
//        user.setLastName(createUserDto.name());
//        user.setEnabled(true);
//        user.setEmail(createUserDto.email());
//        //set user credential
//        CredentialRepresentation credential = new CredentialRepresentation();
//        credential.setTemporary(false);
//        credential.setValue(createUserDto.password());
//        //save credential to user
//        user.setCredentials(List.of(credential));
//        Response responseForException;
//        try(Response response = keycloak.realm(realm).users().create(user)){
//            responseForException = response;
//            if (response.getStatus() == HttpStatus.SC_CREATED) {
//                User users = new User();
//                users.setUuid(getUserIdFromKeycloak(response));
//                users.setEmail(user.getEmail());
//                users.setName(user.getFirstName());
//                users.setIsDeleted(false);
//                sendEmailVerify(keycloak, user, getUserIdFromKeycloak(response),realm,
//                        List.of("VERIFY_EMAIL"));
//                userRepository.save(users);
//                System.out.printf("user id: ",response.getLocation());
//                return  userMapper.userToUserDto(users);
//            }
//        }catch(Exception exception){
//            throw new RuntimeException(exception.getMessage());
//        }
//        throw new RuntimeException("problem during creating user, please check the email again," +
//                "and the status codde: "+responseForException.getStatus());
//    }
//    public String resetPassword(ResetPasswordDto resetPasswordDto){
//        //search user by id
//        UserRepresentation user = keycloak.realm(realm)
//                .users().get(resetPasswordDto.userId()).toRepresentation();
//        if (user!=null){
//            CredentialRepresentation credential = new CredentialRepresentation();
//            credential.setValue(resetPasswordDto.newPassword());
//            //reset password
//            keycloak.realm(realm).users().get(
//                    resetPasswordDto.userId()).resetPassword(credential);
//            return  user.getId();
//        }
//        throw new RuntimeException("customer isn't foundd");
//    }
//    public String forgotPassword(String email){
//        UserRepresentation user = keycloak.realm(realm)
//                .users().searchByEmail(email,true).stream().findFirst().orElse(null);
//        if (user!=null){
//            sendEmailVerify(keycloak, user, user.getId(), realm, List.of("UPDATE_PASSWORD"));
//            return user.getId();
//        }
//        throw new RuntimeException("customer isn't found");
//    }
//    private void sendEmailVerify(Keycloak keycloak, UserRepresentation user,
//                             String userId, String realm,
//                             List<String> actions){
//    //List<String> actions = List.of("VERIFY_EMAIL");
//    user.setRequiredActions(actions);
//    keycloak.realm(realm).users().get(userId)
//            .update(user);
//    keycloak.realm(realm).users().get(userId)
//            .executeActionsEmail(actions);
//}
//    private String getUserIdFromKeycloak(Response response){
//        return response.getLocation()
//                .getPath()
//                .replaceAll(".*/([^/]+)$", "$1");
//    }
}
