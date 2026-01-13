package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@Entity
@Table(name = "item_comments")
@NoArgsConstructor
public class item_comments {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "itemCommentID")
    private Long itemCommentID;

    @ManyToOne
    @JoinColumn(name = "itemID", referencedColumnName = "itemID")
    private item item;

    @ManyToOne
    @JoinColumn(name = "userID", referencedColumnName = "userID")
    private account account;

    @Column(name = "commentDATE")
    private Date commentDATE;

    @Column(name = "itemRATING")
    private int itemRATING;

    @Column(name = "commentCONTENT", columnDefinition = "TEXT")
    private String commentCONTENT;
}
