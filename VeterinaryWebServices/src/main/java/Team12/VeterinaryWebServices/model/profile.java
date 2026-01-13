package Team12.VeterinaryWebServices.model;

import Team12.VeterinaryWebServices.enums.genderEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.IOException;

@Data
@Entity
@Table(name = "profile")
@NoArgsConstructor
public class profile {

        @Id
        @Column(name = "userID")
        private Long userID;

        @Column(name = "profileIMAGE")
        private String profileIMAGE;

        @Column(name = "profileNAME")
        private String profileNAME;

        @Column(name = "profileGENDER")
        @Enumerated(value = EnumType.STRING)
        private genderEnum profileGENDER;

        @Column(name = "profileAGE")
        private int profileAGE;

        @Column(name = "PHONE")
        private String PHONE;

        @OneToOne
        @MapsId
        @JoinColumn(name = "userID", referencedColumnName = "userID")
        private account account;

        public profile(account account, String profileIMAGE, String profileNAME, String profileGENDER, int profileAGE,
                        String PHONE) throws IOException {
                this.account = account;
                this.profileIMAGE = !profileIMAGE.isEmpty()
                                ? "http://10.0.2.2:8080/api/image/getProfile?name=" + profileIMAGE
                                : "http://10.0.2.2:8080/api/image/getProfile?name=defaultProfileIMG.png";
                this.profileNAME = profileNAME;
                this.profileGENDER = genderEnum.valueOf(profileGENDER);
                this.profileAGE = profileAGE;
                this.PHONE = PHONE;
        }
}
