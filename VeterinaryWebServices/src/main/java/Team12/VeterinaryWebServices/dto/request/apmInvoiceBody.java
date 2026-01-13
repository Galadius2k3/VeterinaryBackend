package Team12.VeterinaryWebServices.dto.request;

import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class apmInvoiceBody {
    private Long appointmentID;
    @Pattern(regexp = "\\b(CASH|VISA)\\b", message = "CASH or VISA")
    String paymentMethod;
    private long total;
}
