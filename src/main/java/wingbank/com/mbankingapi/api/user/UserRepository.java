package wingbank.com.mbankingapi.api.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import wingbank.com.mbankingapi.basic.BaseJpaRepository;

import java.util.Optional;

@Repository
public interface UserRepository extends BaseJpaRepository<User,Integer> {
    Optional<User> findByUuid(String uuid);
    boolean existsByUuid(String uuid);
    void deleteByUuid(String uuid);
    @Modifying
    @Query("UPDATE User SET isDeleted = ?1 WHERE uuid = ?2")
    void updateIsDeletedByUuid(Boolean isDeleted, String uuid);
}
