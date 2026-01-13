package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

import Team12.VeterinaryWebServices.enums.paymentMethodEnum;

@Data
@Entity
@Table(name = "purchaseInvoice")
@NoArgsConstructor
public class purchaseInvoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "purchaseInvoiceID")
    private Long purchaseInvoiceID;

    @Column(name = "created_date")
    private LocalDateTime created_date;

    @Column(name = "paid_date")
    private LocalDateTime paid_date;

    @Column(name = "paymentMethod")
    @Enumerated(EnumType.STRING)
    private paymentMethodEnum paymentMethod;

    @Column(name = "total")
    private long total;

    @OneToMany(mappedBy = "purchaseInvoice")
    private List<purchaseDetails> purchaseDetails;

    @ManyToOne
    @JoinColumn(name = "userID", referencedColumnName = "userID")
    private account account;

    public purchaseInvoice(account account, long total, String paymentMethod){
        this.created_date = LocalDateTime.now();
        this.account = account;
        this.total = total;
        this.paymentMethod = paymentMethodEnum.valueOf(paymentMethod);
    }
}
