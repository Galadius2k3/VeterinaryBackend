package Team12.VeterinaryWebServices.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.sql.Date;
import java.util.Collection;
import java.util.List;

@Data
@Entity
@Table(name = "account")
@NoArgsConstructor
public class account implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userID")
    private Long userID;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "username", unique = true)
    private String username;

    @Column(name = "password")
    private String password;

    @Column(name = "password_changed_date")
    private Date password_changed_date;

    @Column(name = "isBanned", columnDefinition = "BOOLEAN DEFAULT FALSE")
    private boolean isBanned;

    @OneToOne(mappedBy = "account", cascade = CascadeType.ALL)
    @PrimaryKeyJoinColumn
    private profile profile;

    @OneToMany(mappedBy = "account")
    private List<pet> pets;

    @OneToMany(mappedBy = "account")
    private List<appointment> appointments;

    @OneToMany(mappedBy = "account")
    private List<appointmentInvoice> appointmentInvoices;

    @OneToMany(mappedBy = "account", fetch = FetchType.EAGER)
    private List<service_comments> service_comments;

    @OneToMany(mappedBy = "account", fetch = FetchType.EAGER)
    private List<item_comments> item_comments;

    @OneToMany(mappedBy = "account")
    private List<purchaseInvoice> purchaseInvoices;

    @OneToMany(mappedBy = "account")
    private List<orderForm> orderForms;

    @ManyToOne
    @JoinColumn(name = "roleCODE", referencedColumnName = "roleCODE")
    private role role;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return role.getAuthorities();
    }

    @Override
    public boolean isAccountNonLocked(){
        return !isBanned;
    }

    public account(String username, String email, String password, role role){
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
    }
}
