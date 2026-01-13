package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.category;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface categoryRepository extends JpaRepository <category, String> {
    @Query(value = "select c.* from category c where c.categorycode = ?1", nativeQuery = true)
    category getCategoryByCODE (String categoryCODE);
}
