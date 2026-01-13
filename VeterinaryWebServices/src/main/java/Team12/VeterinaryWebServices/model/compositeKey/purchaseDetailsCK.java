package Team12.VeterinaryWebServices.model.compositeKey;

import java.io.Serializable;

import Team12.VeterinaryWebServices.model.item;
import Team12.VeterinaryWebServices.model.purchaseInvoice;

import lombok.Data;

@Data
public class purchaseDetailsCK implements Serializable{
    private purchaseInvoice purchaseInvoice;
    private item item;
}
