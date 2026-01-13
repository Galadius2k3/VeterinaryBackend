package Team12.VeterinaryWebServices.viewmodel;

import Team12.VeterinaryWebServices.model.profile;

public record profileVM(String profileNAME, String profileIMG, String Email, String profileGENDER, String roleNAME, int profileAGE, String phone) {
    public static profileVM from (profile p){

        return new profileVM(
                p.getProfileNAME(),
                p.getProfileIMAGE(),
                p.getAccount().getEmail(),
                p.getProfileGENDER().name(),
                p.getAccount().getRole().getRoleCODE().name(),
                p.getProfileAGE(),
                p.getPHONE()
        );
    }
}
