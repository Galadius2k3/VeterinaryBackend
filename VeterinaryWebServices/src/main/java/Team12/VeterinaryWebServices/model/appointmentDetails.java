package Team12.VeterinaryWebServices.model;

import Team12.VeterinaryWebServices.model.compositeKey.appointmentDetailsCK;
import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@Entity
@Table(name = "appointmentDetails")
@IdClass(value = appointmentDetailsCK.class)
@RequiredArgsConstructor
public class appointmentDetails {

    @Id
    @ManyToOne
    @JoinColumn(name = "appointmentID", referencedColumnName = "appointmentID")
    private appointment appointment;

    @Id
    @ManyToOne
    @JoinColumn(name = "serviceCODE", referencedColumnName = "serviceCODE")
    private service service;

    public appointmentDetails(appointment a, service s){
        this.appointment = a;
        this.service = s;
    }
}
