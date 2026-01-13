package Team12.VeterinaryWebServices.api.admin;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Team12.VeterinaryWebServices.dto.request.orderBody;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.service.orderService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/admin/order")
@RequiredArgsConstructor
public class orderAdmin {

    private final orderService orderService;

    @PostMapping("/create")
    public ResponseEntity<?> createOreder(@RequestBody orderBody request) {
        response r = orderService.createOrderForm(request);
        return new ResponseEntity<>(r, r.getStatus());
    }

    @GetMapping
    public ResponseEntity<?> getAllOrder() {
        response r = orderService.getAllOrders();
        return new ResponseEntity<>(r, r.getStatus());
    }

    @GetMapping("/details")
    public ResponseEntity<?> getOrderDetailsByOrderID(@RequestParam Long orderID) {
        response r = orderService.getOrderDetailsByID(orderID);
        return new ResponseEntity<>(r, r.getStatus());
    }

}
