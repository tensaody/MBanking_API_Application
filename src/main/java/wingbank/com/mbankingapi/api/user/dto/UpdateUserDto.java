package wingbank.com.mbankingapi.api.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record UpdateUserDto(
        @NotBlank String name,
        @NotNull String password,
        @NotNull String phoneNumber,
        @NotNull Boolean isStudent,
        String studentCardNo
        //@NotNull List<Integer> roleIds
) {
}
