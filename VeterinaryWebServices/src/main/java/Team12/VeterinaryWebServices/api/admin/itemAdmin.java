package Team12.VeterinaryWebServices.api.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Team12.VeterinaryWebServices.dto.request.itemBody;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.service.itemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/admin/item")
@RequiredArgsConstructor
public class itemAdmin {

    private final itemService itemService;

    @PostMapping("/add")
    public ResponseEntity<?> createItem(@RequestBody itemBody request){
        response r = itemService.create(request);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @PatchMapping("/update")
    public ResponseEntity<?> updateItem(@RequestBody itemBody request){
        response r = itemService.update(request);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteItem(@RequestParam("itemID") Long itemID){
        response r = itemService.delete(itemID);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @GetMapping
    public ResponseEntity<?> getItems(@RequestParam(value = "searchString",required = false) String search,
                                     @RequestParam(value = "categoryCode",required = false) String categoryCode){
        response r = itemService.displayShop(search,categoryCode);
        return new ResponseEntity<>(r,r.getStatus());
    }
    
}