package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "purchaseDetails")
@NoArgsConstructor
public class purchaseDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "purchaseDetailID")
    private Long purchaseDetailID;

    @ManyToOne
    @JoinColumn(name = "purchaseInvoiceID", referencedColumnName = "purchaseInvoiceID")
    private purchaseInvoice purchaseInvoice;

    @ManyToOne
    @JoinColumn(name = "itemID", referencedColumnName = "itemID")
    private item item;

    @ManyToOne
    @JoinColumn(name = "storageID", referencedColumnName = "storageID", nullable = true)
    private storage storage;

    @Column(name = "itemQUANTITY")
    private int itemQUANTITY;

    public purchaseDetails(purchaseInvoice purchaseInvoice, item item, int itemQUANTITY){
        this.purchaseInvoice = purchaseInvoice;
        this.item = item;
        this.storage = null;
        this.itemQUANTITY = itemQUANTITY;
    }
}
