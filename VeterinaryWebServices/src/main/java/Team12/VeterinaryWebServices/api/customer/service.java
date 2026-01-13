package Team12.VeterinaryWebServices.api.customer;

import Team12.VeterinaryWebServices.dto.request.serviceCommentBody;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.service.serviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/customer/service")
@RequiredArgsConstructor
public class service {

    private final serviceService serviceService;

    @GetMapping
    public ResponseEntity<?> getServices(@RequestParam(value = "searchString", required = false) String search,
                                         @RequestParam(value = "serviceCode", required = false) String serviceCode){
        response r = serviceService.displayServices(search,serviceCode);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @GetMapping("/getServiceOverallRatings")
    public ResponseEntity<?> getServiceOverallRatings(@RequestParam String serviceCODE) {
        response r = serviceService.getOverallRating(serviceCODE);
        return new ResponseEntity<>(r,r.getStatus());
    }
    

    @GetMapping("/getServiceDetails")
    public ResponseEntity<?> getItemDetails(@RequestParam("serviceCODE") String serviceCode){
        response r = serviceService.getServiceDetail(serviceCode);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @PostMapping("/postComment")
    public ResponseEntity<?> postComment(@RequestBody serviceCommentBody request){
        response r = serviceService.postComment(request);
        return new ResponseEntity<>(r,r.getStatus());
    }
}
