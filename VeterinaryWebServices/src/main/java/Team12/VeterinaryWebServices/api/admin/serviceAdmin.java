package Team12.VeterinaryWebServices.api.admin;

import Team12.VeterinaryWebServices.dto.request.serviceBody;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.service.serviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/service")
@RequiredArgsConstructor
public class serviceAdmin {

    private final serviceService serviceService;

    @PostMapping("/add")
    public ResponseEntity<?> createService(@RequestBody serviceBody request){
        response r = serviceService.create(request);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @PatchMapping("/update")
    public ResponseEntity<?> updateService(@RequestBody serviceBody request){
        response r = serviceService.update(request);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteService(@RequestParam("serviceCode") String serviceCode){
        response r = serviceService.delete(serviceCode);
        return new ResponseEntity<>(r,r.getStatus());
    }
}
