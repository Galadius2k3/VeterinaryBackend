package Team12.VeterinaryWebServices.api.customer;


import Team12.VeterinaryWebServices.dto.request.profileBody;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.service.profileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/customer/profile")
public class profile {

    private final profileService profileService;

    @PostMapping("/create")
    public ResponseEntity<?> createProfile(@Valid @RequestBody profileBody request){
        response r = profileService.create(request);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @GetMapping("/get")
    public ResponseEntity<?> getProfile(){
        response r = profileService.get();
        return new ResponseEntity<>(r,r.getStatus());
    }

    @PatchMapping("/update")
    public ResponseEntity<?> updateProfile(@Valid @RequestBody profileBody request){
        response r = profileService.update(request);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteProfile(){
        response r = profileService.delete();
        return new ResponseEntity<>(r,r.getStatus());
    }
}
