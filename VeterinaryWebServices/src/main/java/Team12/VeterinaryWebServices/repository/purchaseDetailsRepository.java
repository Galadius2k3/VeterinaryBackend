package Team12.VeterinaryWebServices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Team12.VeterinaryWebServices.model.purchaseDetails;

@Repository
public interface purchaseDetailsRepository extends JpaRepository <purchaseDetails, Long> {
}
