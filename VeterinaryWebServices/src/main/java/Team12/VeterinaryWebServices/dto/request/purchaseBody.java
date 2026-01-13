package Team12.VeterinaryWebServices.dto.request;

import java.util.List;

import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class purchaseBody {

    List<purchaseItemBody> listItems;

    @Pattern(regexp = "\\b(CASH|VISA)\\b", message = "CASH or VISA")
    String paymentMethod;

    long total;
}
