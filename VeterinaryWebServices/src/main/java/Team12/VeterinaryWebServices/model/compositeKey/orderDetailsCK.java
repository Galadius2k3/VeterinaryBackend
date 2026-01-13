package Team12.VeterinaryWebServices.model.compositeKey;

import java.io.Serializable;

import Team12.VeterinaryWebServices.model.item;
import Team12.VeterinaryWebServices.model.orderForm;
import Team12.VeterinaryWebServices.model.storage;

import lombok.Data;

@Data
public class orderDetailsCK implements Serializable{
    private orderForm orderForm;
    private item item;
    private storage storage;
}
