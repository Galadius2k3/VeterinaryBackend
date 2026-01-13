package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.service_comments;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface serviceCommentRepository extends JpaRepository<service_comments,Long> {
    @Query(value = "select avg(c.servicerating) from service_comments c where c.servicecode = ?1", nativeQuery = true)
    float averageServiceRating (String serviceCode);

    @Query(value = "select c.servicerating from service_comments c where c.servicecode = ?1", nativeQuery = true)
    List<Integer> getServiceRatings (String serviceCode);
}
