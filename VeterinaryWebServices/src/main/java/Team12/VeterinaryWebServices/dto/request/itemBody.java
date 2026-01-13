package Team12.VeterinaryWebServices.dto.request;

import lombok.Data;

@Data
public class itemBody {
    private Long itemID;
    private String categoryCODE;
    private String itemNAME;
    private String itemIMAGE;
    private String itemDESCRIPTION;
    private long itemPRICE;
    private boolean itemSHOWN;
}
