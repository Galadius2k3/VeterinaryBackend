package Team12.VeterinaryWebServices.model.compositeKey;

import Team12.VeterinaryWebServices.model.appointment;
import Team12.VeterinaryWebServices.model.service;
import lombok.Data;
import java.io.Serializable;

@Data
public class appointmentDetailsCK implements Serializable {
    private appointment appointment;
    private service service;
}
