package Team12.VeterinaryWebServices.dto.request;

import lombok.Data;

@Data
public class orderDetailsBody {
    private Long storageID;
    private Long itemID;
    private int itemQUANTITY;
}
