package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.appointmentDetails;
import Team12.VeterinaryWebServices.model.compositeKey.appointmentDetailsCK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface appointmentDetailsRepository extends JpaRepository<appointmentDetails, appointmentDetailsCK> {
}
