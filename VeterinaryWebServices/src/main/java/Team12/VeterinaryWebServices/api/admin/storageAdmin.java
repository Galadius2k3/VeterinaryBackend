package Team12.VeterinaryWebServices.api.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.service.storageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/admin/storage")
@RequiredArgsConstructor
public class storageAdmin {
    
    private final storageService storageService;

    @GetMapping
    public ResponseEntity<?> getStorages(){
        response r = storageService.getAll();
        return new ResponseEntity<>(r,r.getStatus());
    }

    @GetMapping("/details")
    public ResponseEntity<?> getStorageItems(@RequestParam Long storageID){
        response r = storageService.getStorageItems(storageID);
        return new ResponseEntity<>(r,r.getStatus());
    }
    
}
