package Team12.VeterinaryWebServices.api.admin;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.service.appointmentService;
import Team12.VeterinaryWebServices.service.purchaseService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/admin/invoices")
@RequiredArgsConstructor
public class invoicesAdmin {
    
    private final purchaseService purchaseService;
    private final appointmentService appointmentService;

    @GetMapping("/purchase")
    public ResponseEntity<?> getPurchaseInvoices(){
        response r = purchaseService.getAllPurchaseHistory();
        return new ResponseEntity<>(r,r.getStatus());
    }

    @GetMapping("/purchase-details")
    public ResponseEntity<?> getPurchaseDetailsByInvoiceID(@RequestParam Long invoiceID){
        response r = purchaseService.getPurchaseDetailsByInvoiceID(invoiceID);
        return new ResponseEntity<>(r,r.getStatus());
    }
    
    @GetMapping("/appointment")
    public ResponseEntity<?> getAppointmentInvoices(){
        response r = appointmentService.getAllAppointmentInvoices();
        return new ResponseEntity<>(r,r.getStatus());
    }
}
