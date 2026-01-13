package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface petRepository extends JpaRepository <pet, Long> {
    @Query(value = "select p.* from pet p where p.petid = ?1", nativeQuery = true)
    pet getByPetID(Long petID);
}
