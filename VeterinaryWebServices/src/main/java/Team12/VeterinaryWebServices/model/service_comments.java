package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "service_comments")
@NoArgsConstructor
public class service_comments {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "serviceCommentID")
    private Long serviceCommentID;

    @ManyToOne
    @JoinColumn(name = "serviceCODE", referencedColumnName = "serviceCODE")
    private service service;

    @ManyToOne
    @JoinColumn(name = "userID", referencedColumnName = "userID")
    private account account;

    @Column(name = "commentDATE")
    private LocalDateTime commentDATE;

    @Column(name = "serviceRATING")
    private int serviceRATING;

    @Column(name = "commentCONTENT", columnDefinition = "TEXT")
    private String commentCONTENT;

    public service_comments(service s, account a, int serviceRATING, String commentCONTENT){
        this.service = s;
        this.account = a;
        this.commentDATE = LocalDateTime.now();
        this.serviceRATING = serviceRATING;
        this.commentCONTENT = commentCONTENT;
    }
}
