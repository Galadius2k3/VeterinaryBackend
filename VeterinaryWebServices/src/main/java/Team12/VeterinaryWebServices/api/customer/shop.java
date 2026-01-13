package Team12.VeterinaryWebServices.api.customer;

import Team12.VeterinaryWebServices.dto.request.purchaseBody;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.service.itemService;
import Team12.VeterinaryWebServices.service.purchaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/customer/shop")
@RequiredArgsConstructor
public class shop {

    private final itemService itemService;
    private final purchaseService purchaseService;

    @GetMapping
    public ResponseEntity<?> getShop(@RequestParam(value = "searchString", required = false) String search,
            @RequestParam(value = "categoryCode", required = false) String categoryCode) {
        response r = itemService.displayShop(search, categoryCode);
        return new ResponseEntity<>(r, r.getStatus());
    }

    @GetMapping("/getItemDetails")
    public ResponseEntity<?> getItemDetails(@RequestParam("itemID") Long itemID) {
        response r = itemService.getItemDetail(itemID);
        return new ResponseEntity<>(r, r.getStatus());
    }

    @GetMapping("/getRandom")
    public ResponseEntity<?> getRandom() {
        response r = itemService.getRandom();
        return new ResponseEntity<>(r, r.getStatus());
    }

    @PostMapping("/purchase")
    public ResponseEntity<?> purchaseItems(@RequestBody purchaseBody request) {
        response r = purchaseService.purchaseItems(request);
        return new ResponseEntity<>(r, r.getStatus());
    }

    @GetMapping("/purchase-history")
    public ResponseEntity<?> getPurchaseHistory() {
        response r = purchaseService.getUserPurchases();
        return new ResponseEntity<>(r, r.getStatus());
    }

    @GetMapping("/purchase-details")
    public ResponseEntity<?> getPurchaseDetails(@RequestParam("invoiceID") Long invoiceID) {
        response r = purchaseService.getUserPurchaseDetailsByInvoiceID(invoiceID);
        return new ResponseEntity<>(r, r.getStatus());
    }
}
