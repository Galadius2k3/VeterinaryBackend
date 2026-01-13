package Team12.VeterinaryWebServices.api.account;

import Team12.VeterinaryWebServices.dto.request.loginBody;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.model.account;
import Team12.VeterinaryWebServices.service.accountService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/account/login")
public class login {

    private final accountService accountService;
    
    @PostMapping
    public ResponseEntity<?> defaultLogin (@Valid @RequestBody loginBody request, HttpServletRequest servletRequest){
        HttpSession session = servletRequest.getSession(true);
        account userAccount = accountService.defaultLogin(request);
        if(userAccount != null)
        {
            session.setAttribute("userID",userAccount.getUserID());
            response r = new response("Log in success!",HttpStatus.OK);
            return new ResponseEntity<>(r,r.getStatus());
        }

        response r = new response("Please check your username or password!",HttpStatus.CONFLICT);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @GetMapping("/getCurrentUser")
    public ResponseEntity<?> getCurrentUser(HttpServletRequest servletRequest) {
        HttpSession session = servletRequest.getSession(false);
        if(session != null)
        {
            response r = accountService.getCurrentUser((Long) session.getAttribute("userID"));
            return new ResponseEntity<>(r,r.getStatus());
        }
        return new ResponseEntity<>("Invalid session!",HttpStatus.BAD_REQUEST);
    }
    
}
