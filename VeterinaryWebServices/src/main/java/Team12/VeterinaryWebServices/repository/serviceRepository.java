package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface serviceRepository extends JpaRepository<service, String> {
    @Query(value = "select s.* from service s where s.servicecode = ?1", nativeQuery = true)
    service getServiceByCode (String serviceCode);

    @Query(value = "select * from service s where (?1 is null or ?1 = '' or s.servicename like ?1) and (?2 is null or ?2 = '' or s.servicecode = ?2)", nativeQuery = true)
    List<service> getAllServiceByCondition (String search, String serviceCode);
}
