package Team12.VeterinaryWebServices.dto.request;

import lombok.Data;

@Data
public class serviceBody {
    private String serviceCode;
    private String serviceName;
    private String workingDate;
    private long servicePrice;
    private String description;
}
