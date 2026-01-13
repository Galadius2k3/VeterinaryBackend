package Team12.VeterinaryWebServices.model;

import Team12.VeterinaryWebServices.enums.animalEnum;
import Team12.VeterinaryWebServices.enums.genderEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.List;

@Data
@Entity
@Table(name = "pet")
@NoArgsConstructor
public class pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "petID")
    private Long petID;

    @Column(name = "petIMAGE")
    private String petIMAGE;

    @Column(name = "petNAME")
    private String petNAME;

    @Column(name = "petGENDER")
    @Enumerated(value = EnumType.STRING)
    private genderEnum petGENDER;

    @Column(name = "petAGE")
    private int petAGE;

    @Column(name = "animal")
    @Enumerated(EnumType.STRING)
    private animalEnum animal;

    @Column(name = "petSPECIE")
    private String petSPECIE;

    @OneToMany(mappedBy = "pet")
    private List<appointment> appointments;

    @ManyToOne
    @JoinColumn(name = "userID", referencedColumnName = "userID")
    private account account;

    public pet(account account, String petIMAGE, String petNAME, String petGENDER, int petAGE, String animal,
            String petSPECIE) throws IOException {
        this.account = account;
        this.petIMAGE = !petIMAGE.isEmpty() ? "http://10.0.2.2:8080/api/image/getProfile?name=" + petIMAGE
                : "http://10.0.2.2:8080/api/image/getProfile?name=defaultProfileIMG.png";
        this.petNAME = petNAME;
        this.petGENDER = genderEnum.valueOf(petGENDER);
        this.petAGE = petAGE;
        this.animal = animalEnum.valueOf(animal);
        this.petSPECIE = petSPECIE;
    }
}
