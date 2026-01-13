package Team12.VeterinaryWebServices.api.account;

import Team12.VeterinaryWebServices.dto.request.registryBody;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.service.accountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/account/register")
public class register {

    private final accountService accountService;

    @PostMapping
    private ResponseEntity<?> defaultRegistry (@Valid @RequestBody registryBody request){
        response r = accountService.defaultRegistry(request);
        return new ResponseEntity<>(r,r.getStatus());
    }
}
