package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@Table(name = "storage")
@NoArgsConstructor
public class storage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "storageID")
    private Long storageID;

    @OneToOne(mappedBy = "storage")
    private department department;

    @OneToMany(mappedBy = "storage")
    private List<storage_items> storage_items;

    @OneToMany(mappedBy = "storage")
    private List<purchaseDetails> purchaseDetails;

}
