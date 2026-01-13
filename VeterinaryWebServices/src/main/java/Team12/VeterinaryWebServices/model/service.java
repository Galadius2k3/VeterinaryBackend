package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@Table(name = "service")
@NoArgsConstructor
public class service {

    @Id
    @Column(name = "serviceCODE")
    private String serviceCODE;

    @Column(name = "serviceNAME")
    private String serviceNAME;

    @Column(name = "servicePRICE", columnDefinition = "INT DEFAULT 0")
    private long servicePRICE;

    @Column(name = "serviceRATING", columnDefinition = "FLOAT DEFAULT 0")
    private float serviceRATING;

    @Column(name = "working_date")
    private String working_date;

    @Lob
    @Column(name = "serviceDESCRIPTION")
    private String serviceDESCRIPTION;

    @OneToMany(mappedBy = "service", fetch = FetchType.EAGER)
    private List<service_comments> comments;

    @OneToMany(mappedBy = "service")
    private List<appointmentDetails> appointmentDetails;

    public service(String serviceCODE, String serviceNAME, String working_date, long servicePRICE, String serviceDESCRIPTION){
        this.serviceCODE = serviceCODE;
        this.serviceNAME = serviceNAME;
        this.working_date = working_date;
        this.servicePRICE = servicePRICE;
        this.serviceDESCRIPTION = serviceDESCRIPTION;
    }
}
