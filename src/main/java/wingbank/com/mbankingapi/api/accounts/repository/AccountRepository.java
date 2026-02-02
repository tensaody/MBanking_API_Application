package wingbank.com.mbankingapi.api.accounts.repository;

import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import wingbank.com.mbankingapi.api.accounts.Account;

import java.util.List;
import java.util.Optional;


@Repository
public interface AccountRepository extends JpaRepository<Account, Integer> {
    //Page<Account> findAllAccounts(Pageable pageable);
    Optional<Account> findAccountByUuid(String uuid);
}
