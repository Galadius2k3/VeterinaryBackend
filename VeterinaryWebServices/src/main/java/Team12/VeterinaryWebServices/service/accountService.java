package Team12.VeterinaryWebServices.service;

import Team12.VeterinaryWebServices.enums.roleEnum;
import Team12.VeterinaryWebServices.model.role;
import Team12.VeterinaryWebServices.dto.request.loginBody;
import Team12.VeterinaryWebServices.dto.request.registryBody;
import Team12.VeterinaryWebServices.error.custom;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.model.account;
import Team12.VeterinaryWebServices.repository.accountRepository;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class accountService {

    private final accountRepository accountRepository;

    public account defaultLogin(loginBody request){

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);
        account login = accountRepository.getByUsername(request.getUsername());

        if (login == null || !encoder.matches(request.getPassword(), login.getPassword()))
            return null;

        return login;
    }

    public response defaultRegistry(registryBody request){

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);

        if(accountRepository.getByUsername(request.getUsername()) == null)
        {
            account account = new account(
                    request.getUsername(),
                    request.getEmail(),
                    encoder.encode(request.getPassword()),
                    new role(roleEnum.CUSTOMER)
            );

            accountRepository.save(account);

            return new response("User registered!",HttpStatus.CREATED);
        }

        return new response(custom.USER_ALREADY_EXIST);
    }

    public response getCurrentUser(Long userID){
        
        account a = accountRepository.getByUserID(userID);
        if(a == null)
            return new response(custom.USER_NOT_FOUND);

        Map<String,Object> userDetails = new HashMap<>();
        userDetails.put("userNAME", a.getUsername());
        userDetails.put("role", a.getRole().getRoleCODE());

        return new response(userDetails,HttpStatus.OK);
    }
}
