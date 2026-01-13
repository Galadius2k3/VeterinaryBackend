package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import Team12.VeterinaryWebServices.enums.paymentMethodEnum;

@Data
@Entity
@Table(name = "appointmentInvoice")
@NoArgsConstructor
public class appointmentInvoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "appointmentInvoiceID")
    private Long appointmentInvoiceID;

    @Column(name = "created_date")
    private LocalDateTime created_date;

    @Column(name = "paid_date")
    private LocalDateTime paid_date;

    @Column(name = "total")
    private long total;

    @Column(name = "paymentMethod")
    @Enumerated(EnumType.STRING)
    private paymentMethodEnum paymentMethod;

    @OneToOne(mappedBy = "appointmentInvoice")
    private appointment appointment;

    @ManyToOne
    @JoinColumn(name = "userID", referencedColumnName = "userID")
    private account account;

    public appointmentInvoice(account account, appointment appointment, String paymentMethod, long total){
        this.account = account;
        this.appointment = appointment;
        this.created_date = LocalDateTime.now();
        this.paymentMethod = paymentMethodEnum.valueOf(paymentMethod);
        this.total = total;
    }
}
