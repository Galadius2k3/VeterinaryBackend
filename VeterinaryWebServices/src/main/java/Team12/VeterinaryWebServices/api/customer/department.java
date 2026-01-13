package Team12.VeterinaryWebServices.api.customer;

import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.service.departmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customer/department")
@RequiredArgsConstructor
public class department {

    private final departmentService departmentService;

    @GetMapping
    public ResponseEntity<?> getAllDepartment()
    {
        response r = departmentService.getAllDepartments();
        return new ResponseEntity<>(r,r.getStatus());
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchDepartmentByName(@RequestParam("string") String string)
    {
        response r = departmentService.searchByString(string);
        return new ResponseEntity<>(r,r.getStatus());
    }
}
