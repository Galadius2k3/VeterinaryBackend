package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.appointmentInvoice;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface appointmentInvoiceRepository extends JpaRepository <appointmentInvoice, Long> {
    @Query(value = "select i.* from appointment_invoice i order by i.created_date", nativeQuery = true)
    List<appointmentInvoice> getAllAppointmentInvoices();

    @Query(value = "select i.* from appointment_invoice i where i.userid = ?1 order by i.created_date", nativeQuery = true)
    List<appointmentInvoice> getAllUserAppointmentInvoices(Long userID);
}
