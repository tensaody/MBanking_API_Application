package wingbank.com.mbankingapi.api.useraccount.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import wingbank.com.mbankingapi.api.accounts.UserAccount;

import java.util.Optional;

@Repository
public interface UserAccountRepository extends JpaRepository<UserAccount, Integer> {
    Optional<UserAccount> findByUuid(String uuid);
}
