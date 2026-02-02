package wingbank.com.mbankingapi.api.user;


import org.springframework.data.repository.CrudRepository;
import wingbank.com.mbankingapi.api.authority.Role;
import wingbank.com.mbankingapi.basic.BaseJpaRepository;

import java.util.List;

public interface UserRoleRepository extends BaseJpaRepository<UserRole, Integer> {
    List<UserRole> findByUser(User user);
    void deleteByUser(User user);


}
