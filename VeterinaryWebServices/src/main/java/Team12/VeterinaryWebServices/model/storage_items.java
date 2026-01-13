package Team12.VeterinaryWebServices.model;

import Team12.VeterinaryWebServices.model.compositeKey.storage_itemsCK;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "storage_items")
@IdClass(value = storage_itemsCK.class)
@NoArgsConstructor
public class storage_items {

    @Id
    @ManyToOne
    @JoinColumn(name = "storageID", referencedColumnName = "storageID")
    private storage storage;

    @Id
    @ManyToOne
    @JoinColumn(name = "itemID", referencedColumnName = "itemID")
    private item item;

    @Column(name = "itemQUANTIY")
    private int itemQUANTITY;

    public storage_items(storage storage, item item, int itemQUANTITY){
        this.storage = storage;
        this.item = item;
        this.itemQUANTITY = itemQUANTITY;
    }
}
