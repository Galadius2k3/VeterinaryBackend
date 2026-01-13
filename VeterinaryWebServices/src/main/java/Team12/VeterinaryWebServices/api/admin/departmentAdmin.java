package Team12.VeterinaryWebServices.api.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Team12.VeterinaryWebServices.dto.request.departmentBody;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.service.departmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/admin/department")
@RequiredArgsConstructor
public class departmentAdmin {

    private final departmentService departmentService;

    @PostMapping("/add")
    public ResponseEntity<?> createDepartment(@RequestBody departmentBody request){
        response r = departmentService.create(request);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @PatchMapping("/update")
    public ResponseEntity<?> updateDepartment(@RequestBody departmentBody request){
        response r = departmentService.update(request);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteDepartment(@RequestParam("departmentID") Long departmentID){
        response r = departmentService.delete(departmentID);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @GetMapping
    public ResponseEntity<?> getAllDepartment(){
        response r = departmentService.getAllDepartments();
        return new ResponseEntity<>(r,r.getStatus());
    }
    
}
