package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "department")
@NoArgsConstructor
public class department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "departmentID")
    private Long departmentID;

    @Column(name = "departmentNAME")
    private String departmentNAME;

    @Column(name = "departmentADDRESS")
    private String address;

    @OneToOne
    @JoinColumn(name = "storageID", referencedColumnName = "storageID")
    private storage storage;

    public department(String departmentNAME, String address, storage storage){
        this.departmentNAME = departmentNAME;
        this.address = address;
        this.storage = storage;
    }
}
