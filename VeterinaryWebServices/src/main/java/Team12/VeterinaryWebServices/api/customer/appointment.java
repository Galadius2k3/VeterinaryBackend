package Team12.VeterinaryWebServices.api.customer;

import Team12.VeterinaryWebServices.dto.request.apmInvoiceBody;
import Team12.VeterinaryWebServices.dto.request.bookApmBody;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.service.appointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequiredArgsConstructor
    @RequestMapping("/api/customer/appointment")
public class appointment {

    private final appointmentService appointmentService;

    @GetMapping
    public ResponseEntity<?> getCurrentUserAppointment()
    {
        response r = appointmentService.getCurrentUserAppointment();
        return new ResponseEntity<>(r,r.getStatus());
    }

    @PostMapping("/book")
    public ResponseEntity<?> bookAppointment(@RequestBody bookApmBody request){
        response r = appointmentService.bookAppointment(request);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @PostMapping("/pay")
    public ResponseEntity<?> payAppointment(@RequestBody apmInvoiceBody request){
        response r = appointmentService.payAppointment(request);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @GetMapping("/getDetail")
    public ResponseEntity<?> getAppointmentDetails(@RequestParam("appointmentID") Long appointmentID)
    {
        response r = appointmentService.getDetails(appointmentID);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @GetMapping("/invoices")
    public ResponseEntity<?> getUserAppointmentInvoices() {
        response r = appointmentService.getAllUserAppointmentInvoices();
        return new ResponseEntity<>(r,r.getStatus());
    }
    
}
