package Team12.VeterinaryWebServices.service;

import Team12.VeterinaryWebServices.dto.request.petBody;
import Team12.VeterinaryWebServices.enums.animalEnum;
import Team12.VeterinaryWebServices.enums.genderEnum;
import Team12.VeterinaryWebServices.error.custom;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.model.account;
import Team12.VeterinaryWebServices.model.pet;
import Team12.VeterinaryWebServices.repository.accountRepository;
import Team12.VeterinaryWebServices.repository.petRepository;
import Team12.VeterinaryWebServices.viewmodel.petVM;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class petService {

    private final accountRepository accountRepository;
    private final petRepository petRepository;

    public response create(petBody request){

        try{
            SecurityContext contextHolder = SecurityContextHolder.getContext();
            account a = accountRepository.getByUserID(Long.valueOf(contextHolder.getAuthentication().getName()));

            if(a == null)
                return new response(custom.USER_NOT_FOUND);

            pet p = new pet(
                    a,
                    request.getPetIMAGE(),
                    request.getPetNAME(),
                    request.getPetGENDER(),
                    request.getPetAGE(),
                    request.getAnimal(),
                    request.getPetSPECIE()
            );
            petRepository.save(p);

            return new response("Pet created!",HttpStatus.OK);
        }
        catch (Exception ex)
        {
            return new response(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public response update(petBody request) {

        try{
            SecurityContext contextHolder = SecurityContextHolder.getContext();
            pet p = petRepository.getByPetID(request.getPetID());
            if(p == null)
                return new response(custom.NO_PET_FOUND);
            if(!Objects.equals(p.getAccount().getUserID(), Long.valueOf(contextHolder.getAuthentication().getName())))
                return new response(custom.NOT_YOUR_PET);

            p.setPetIMAGE(request.getPetIMAGE());
            p.setPetNAME(request.getPetNAME());
            p.setPetAGE(request.getPetAGE());
            p.setAnimal(animalEnum.valueOf(request.getAnimal()));
            p.setPetGENDER(genderEnum.valueOf(request.getPetGENDER()));
            p.setPetSPECIE(request.getPetSPECIE());
            petRepository.save(p);

            return new response("Pet updated!",HttpStatus.OK);
        }
        catch (Exception ex)
        {
            return new response(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public response getAllUserPet(){
        SecurityContext contextHolder = SecurityContextHolder.getContext();
        account a = accountRepository.getByUserID(Long.valueOf(contextHolder.getAuthentication().getName()));
        List<pet> list = a.getPets();
        if(list.isEmpty())
            return new response(custom.YOU_NO_PET);
        return new response(list.stream().map(petVM.petDetail::from).toList(),HttpStatus.OK);
    }

    public response getPetDetails(Long petID){
        SecurityContext contextHolder = SecurityContextHolder.getContext();
        pet p = petRepository.getByPetID(petID);
        if(p == null)
            return new response(custom.NO_PET_FOUND);
        if(!Objects.equals(p.getAccount().getUserID(), Long.valueOf(contextHolder.getAuthentication().getName())))
            return new response(custom.NOT_YOUR_PET);

        return new response(petVM.petDetail.from(p),HttpStatus.OK);
    }

    public response delete(Long petID){
        SecurityContext contextHolder = SecurityContextHolder.getContext();
        pet p = petRepository.getByPetID(petID);
        if(p == null)
            return new response(custom.NO_PET_FOUND);
        if(!Objects.equals(p.getAccount().getUserID(), Long.valueOf(contextHolder.getAuthentication().getName())))
            return new response(custom.NOT_YOUR_PET);
        petRepository.delete(p);
        return new response("Pet deleted!",HttpStatus.OK);
    }
}
