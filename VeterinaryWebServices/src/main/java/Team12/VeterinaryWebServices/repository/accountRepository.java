package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface accountRepository extends JpaRepository <account, Long> {

    @Query(value = "select a.* from account a where a.username = ?1", nativeQuery = true)
    account getByUsername(String username);

    @Query(value = "select a.* from account a where a.userid = ?1", nativeQuery = true)
    account getByUserID(Long userID);

}
