package Team12.VeterinaryWebServices.dto.request;

import lombok.Data;

@Data
public class messageBody {
    private String receiver;
    private String sender;
    private String senderName;
    private String message;
}
