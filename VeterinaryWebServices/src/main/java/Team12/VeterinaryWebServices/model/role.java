package Team12.VeterinaryWebServices.model;

import Team12.VeterinaryWebServices.enums.roleEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "role")
@NoArgsConstructor
public class role implements Serializable {

    @Id
    @Column(name = "roleCODE")
    @Enumerated(value = EnumType.STRING)
    private roleEnum roleCODE;

    @Lob
    @Column(name = "roleDESCRIPTION")
    private String roleDESCRIPTION;

    @OneToMany(mappedBy = "role")
    private List<account> account;

    public role(roleEnum roleCODE){
        this.roleCODE = roleCODE;
    }

    public List<SimpleGrantedAuthority> getAuthorities() {
        var authorities = new ArrayList<SimpleGrantedAuthority>();
        authorities.add(new SimpleGrantedAuthority("ROLE_" + this.roleCODE));
        return authorities;
    }
}
