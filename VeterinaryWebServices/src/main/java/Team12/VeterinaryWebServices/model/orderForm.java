package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

import Team12.VeterinaryWebServices.enums.orderStatus;

@Data
@Entity
@Table(name = "orderForm")
@NoArgsConstructor
public class orderForm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "orderID")
    private Long orderID;

    @Column(name = "orderedDATE")
    private LocalDateTime orderedDATE;

    @Column(name = "dueDATE")
    private LocalDateTime dueDATE;

    @Column(name = "orderSTATUS")
    private orderStatus orderSTATUS;

    @OneToMany(mappedBy = "orderForm")
    private List<orderDetails> orderDetails;

    @ManyToOne
    @JoinColumn(name = "userID", referencedColumnName = "userID")
    private account account;

    public orderForm(account account, LocalDateTime dueDATE){
        this.orderedDATE = LocalDateTime.now();
        this.dueDATE = dueDATE;
        this.orderSTATUS = orderStatus.Complete;
        this.account = account;
    }
}
