package wingbank.com.mbankingapi.api.user.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;

import java.util.List;

@Builder
public record UserDto(
        String uuid,
        String name,
        String gender,
        String email,
        String password,
        String phoneNumber,
        Boolean isStudent,
        @JsonInclude(value = JsonInclude.Include.NON_NULL)
        String studentCardNo,
        Boolean isVerified,
        Boolean isDeleted,
        List<UserRoleDto> userRoles
) {
}
