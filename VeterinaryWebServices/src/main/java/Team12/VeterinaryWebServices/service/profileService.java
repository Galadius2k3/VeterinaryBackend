package Team12.VeterinaryWebServices.service;

import Team12.VeterinaryWebServices.dto.request.profileBody;
import Team12.VeterinaryWebServices.enums.genderEnum;
import Team12.VeterinaryWebServices.error.custom;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.model.account;
import Team12.VeterinaryWebServices.model.profile;
import Team12.VeterinaryWebServices.repository.accountRepository;
import Team12.VeterinaryWebServices.repository.profileRepository;
import Team12.VeterinaryWebServices.viewmodel.profileVM;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class profileService {

    private final profileRepository profileRepository;
    private final accountRepository accountRepository;

    public response create(profileBody request) {

        SecurityContext securityContext = SecurityContextHolder.getContext();
        account a = accountRepository.getByUserID(Long.valueOf(securityContext.getAuthentication().getName()));

        try {
            if (a == null)
                return new response(custom.USER_NOT_FOUND);
            else if (a.getProfile() != null)
                return new response(custom.PROFILE_ALREADY_EXIST);

            profile p = new profile(
                    a,
                    request.getProfileIMG(),
                    request.getProfileNAME(),
                    request.getProfileGENDER(),
                    request.getProfileAGE(),
                    request.getPhone());

            profileRepository.save(p);

            return new response("Profile created!", HttpStatus.ACCEPTED);
        } catch (Exception exception) {
            return new response(exception, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public response update(profileBody request) {

        SecurityContext securityContext = SecurityContextHolder.getContext();
        profile p = profileRepository.getByUserID(Long.valueOf(securityContext.getAuthentication().getName()));

        try {
            if (p == null)
                return new response(custom.PROFILE_DOES_NOT_EXIST);

            if (!Objects.equals(request.getProfileIMG(), null))
                p.setProfileIMAGE("http://10.0.2.2:8080/api/image/getProfile?name=" + request.getProfileIMG());

            p.setProfileNAME(request.getProfileNAME());
            p.setProfileGENDER(genderEnum.valueOf(request.getProfileGENDER()));
            p.setProfileAGE(request.getProfileAGE());
            p.setPHONE(request.getPhone());
            profileRepository.save(p);

            return new response("Profile updated!", HttpStatus.ACCEPTED);
        } catch (Exception exception) {
            return new response(exception, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public response get() {
        SecurityContext securityContext = SecurityContextHolder.getContext();
        profile p = profileRepository.getByUserID(Long.valueOf(securityContext.getAuthentication().getName()));
        if (p != null)
            return new response(profileVM.from(p), HttpStatus.OK);
        return new response(custom.PROFILE_DOES_NOT_EXIST);
    }

    public response delete() {
        SecurityContext securityContext = SecurityContextHolder.getContext();
        profile p = profileRepository.getByUserID(Long.valueOf(securityContext.getAuthentication().getName()));
        if (p == null)
            return new response(custom.PROFILE_DOES_NOT_EXIST);
        profileRepository.delete(p);
        return new response("Profile deleted!", HttpStatus.OK);
    }
}
