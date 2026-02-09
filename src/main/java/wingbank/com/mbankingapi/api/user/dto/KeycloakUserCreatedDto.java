package wingbank.com.mbankingapi.api.user.dto;

public record KeycloakUserCreatedDto(
        String firstName,
        String lastName,
        String email,
        String password
) {
}
