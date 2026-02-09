package wingbank.com.mbankingapi.api.user.dto;


import jakarta.validation.constraints.*;
import lombok.Builder;

import java.util.List;


public record CreateUserDto(
        //String uuid,
        @NotBlank @Size(min = 6, max = 30)
        String name,
        @NotBlank
        String gender,
        @NotBlank @Email
        String email,
        //@NotBlank @Size(min = 8, max = 25)
        @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$",
                message = "Password must be at least 8 characters")
        String password,
        @NotBlank
        String phoneNumber,
        @NotNull
        Boolean isStudent,
        String studentCardNo,
        @NotNull
        List<Integer> roleIds
        //Boolean isStudent,
        //String studentCardNo
) {
}
