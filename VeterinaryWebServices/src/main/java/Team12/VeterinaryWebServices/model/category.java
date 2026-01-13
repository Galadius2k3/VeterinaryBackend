package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@Table(name = "category")
@NoArgsConstructor
public class category {

    @Id
    @Column(name = "categoryCODE")
    private String categoryCODE;

    @Column(name = "categoryNAME")
    private String categoryNAME;

    @OneToMany(mappedBy = "category")
    private List<item> items;

}
