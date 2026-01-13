package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface appointmentRepository extends JpaRepository <appointment, Long> {
    @Query(value = "select * from appointment a where a.userid = ?1", nativeQuery = true)
    List<appointment> getUserAppointment(Long userId);

    @Query(value = "select a.* from appointment a where a.appointmentid = ?1", nativeQuery = true)
    appointment getAppointment(Long appointmentID);
}
