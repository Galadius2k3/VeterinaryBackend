package Team12.VeterinaryWebServices.api.customer;

import Team12.VeterinaryWebServices.dto.request.petBody;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.service.petService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/customer/pet")
public class pet {

    private final petService petService;

    @PostMapping("/create")
    public ResponseEntity<?> createPet(@Valid @RequestBody petBody request){
        response r = petService.create(request);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @PatchMapping("/update")
    public ResponseEntity<?> updatePet(@Valid @RequestBody petBody request){
        response r = petService.update(request);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deletePet(@RequestParam("petID") Long petID){
        response r = petService.delete(petID);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @GetMapping
    public ResponseEntity<?> getPet(){
        response r = petService.getAllUserPet();
        return new ResponseEntity<>(r,r.getStatus());
    }

    @GetMapping("/getDetail")
    public ResponseEntity<?> getPetDetails(@RequestParam("petID") Long petID){
        response r = petService.getPetDetails(petID);
        return new ResponseEntity<>(r,r.getStatus());
    }
}
