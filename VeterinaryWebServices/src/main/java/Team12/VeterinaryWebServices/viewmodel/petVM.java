package Team12.VeterinaryWebServices.viewmodel;

import Team12.VeterinaryWebServices.model.pet;

public record petVM() {

    public record compact(Long petID, String petNAME, String petIMAGE){
        public static compact from (pet p){
            return new compact(
                    p.getPetID(),
                    p.getPetNAME(),
                    p.getPetIMAGE()
            );
        }
    }

    public record petDetail(Long petID, String petNAME, String petGENDER, int petAGE, String animal, String petSPECIE, String petIMAGE){
        public static petDetail from (pet p){
            return new petDetail(
                    p.getPetID(),
                    p.getPetNAME(),
                    p.getPetGENDER().name(),
                    p.getPetAGE(),
                    p.getAnimal().name(),
                    p.getPetSPECIE(),
                    p.getPetIMAGE()
            );
        }
    }
}
