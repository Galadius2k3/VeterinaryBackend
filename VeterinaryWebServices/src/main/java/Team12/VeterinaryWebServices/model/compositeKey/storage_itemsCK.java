package Team12.VeterinaryWebServices.model.compositeKey;

import java.io.Serializable;

import Team12.VeterinaryWebServices.model.item;
import Team12.VeterinaryWebServices.model.storage;
import lombok.Data;

@Data
public class storage_itemsCK implements Serializable{
    public storage storage;
    public item item;
}
