package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "orderDetails")
@NoArgsConstructor
public class orderDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "orderDetailID")
    private Long orderDetailsID;

    @ManyToOne
    @JoinColumn(name = "orderID", referencedColumnName = "orderID")
    private orderForm orderForm;

    @ManyToOne
    @JoinColumn(name = "itemID", referencedColumnName = "itemID")
    private item item;

    @ManyToOne
    @JoinColumn(name = "storageID", referencedColumnName = "storageID")
    private storage storage;

    @Column(name = "itemQUANTITY")
    private int itemQUANTITY;

    public orderDetails (orderForm orderForm, storage storage, item item, int itemQUANTITY){
        this.orderForm = orderForm;
        this.storage = storage;
        this.item = item;
        this.itemQUANTITY = itemQUANTITY;
    }
}
