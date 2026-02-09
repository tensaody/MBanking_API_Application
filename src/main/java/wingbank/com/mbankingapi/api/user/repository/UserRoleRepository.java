package wingbank.com.mbankingapi.api.user.repository;


import wingbank.com.mbankingapi.api.user.User;
import wingbank.com.mbankingapi.api.user.UserRole;
import wingbank.com.mbankingapi.basic.BaseJpaRepository;

import java.util.List;

public interface UserRoleRepository extends BaseJpaRepository<UserRole, Integer> {
    List<UserRole> findByUser(User user);
    void deleteByUser(User user);
}
