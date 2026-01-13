package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

import Team12.VeterinaryWebServices.enums.apmStatus;

@Data
@Entity
@Table(name = "appointment")
@RequiredArgsConstructor
public class appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "appointmentID")
    private Long appointmentID;

    @ManyToOne
    @JoinColumn(name = "petID", referencedColumnName = "petID")
    private pet pet;

    @ManyToOne
    @JoinColumn(name = "userID", referencedColumnName = "userID")
    private account account;

    @ManyToOne
    @JoinColumn(name = "departmentID", referencedColumnName = "departmentID")
    private department department;

    @Column(name = "appointmentDATE")
    private LocalDateTime appointmentDATE;

    @Column(name = "appointmentSTATUS")
    @Enumerated(value = EnumType.STRING)
    private apmStatus appointmentSTATUS;

    @OneToOne
    @JoinColumn(name = "appointmentInvoiceID", referencedColumnName = "appointmentInvoiceID")
    private appointmentInvoice appointmentInvoice;

    @OneToMany(mappedBy = "appointment")
    private List<appointmentDetails> appointmentDetails;

    public appointment(account a, pet p, LocalDateTime dateTime, department d){
        this.account = a;
        this.pet = p;
        this.appointmentDATE = dateTime;
        this.department = d;
        this.appointmentSTATUS = apmStatus.Pending;
    }
}
