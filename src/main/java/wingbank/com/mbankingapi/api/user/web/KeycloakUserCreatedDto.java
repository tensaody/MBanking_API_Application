package wingbank.com.mbankingapi.api.user.web;

public record KeycloakUserCreatedDto(
        String firstName,
        String lastName,
        String email,
        String password
) {
}
