package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@Table(name = "item")
@NoArgsConstructor
public class item {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "itemID")
        private Long itemID;

        @Column(name = "itemIMAGE")
        private String itemIMAGE;

        @Column(name = "itemNAME")
        private String itemNAME;

        @Column(name = "itemDESCRIPTION")
        private String itemDESCRIPTION;

        @Column(name = "itemPRICE", columnDefinition = "INT DEFAULT 0")
        private long itemPRICE;

        @Column(name = "itemRATING", columnDefinition = "DOUBLE DEFAULT 0")
        private double itemRATING;

        @Column(name = "itemSHOWN", columnDefinition = "BOOLEAN DEFAULT TRUE")
        private boolean itemSHOWN;

        @OneToMany(mappedBy = "item")
        private List<item_comments> comments;

        @OneToMany(mappedBy = "item")
        private List<storage_items> storage_items;

        @OneToMany(mappedBy = "item")
        private List<purchaseDetails> purchaseDetails;

        @ManyToOne
        @JoinColumn(name = "categoryCODE", referencedColumnName = "categoryCODE")
        private category category;

        public item(category category, String itemNAME, String itemIMAGE, String itemDESCRIPTION, long itemPRICE,
                        boolean itemSHOWN) {
                this.category = category;
                this.itemIMAGE = !itemIMAGE.isEmpty() ? "http://10.0.2.2:8080/api/image/getItem?name=" + itemIMAGE
                                : "http://10.0.2.2:8080/api/image/getItem?name=defaultItemIMG.png";
                this.itemNAME = itemNAME;
                this.itemDESCRIPTION = itemDESCRIPTION;
                this.itemPRICE = itemPRICE;
                this.itemSHOWN = itemSHOWN;
        }
}
