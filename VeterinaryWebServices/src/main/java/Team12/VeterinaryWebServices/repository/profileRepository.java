package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface profileRepository extends JpaRepository <profile, Long> {

    @Query(value = "select p.* from profile p where p.userID = ?1", nativeQuery = true)
    profile getByUserID(Long userID);
}
