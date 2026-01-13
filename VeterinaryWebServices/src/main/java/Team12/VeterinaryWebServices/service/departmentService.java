package Team12.VeterinaryWebServices.service;

import Team12.VeterinaryWebServices.dto.request.departmentBody;
import Team12.VeterinaryWebServices.error.custom;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.model.department;
import Team12.VeterinaryWebServices.model.storage;
import Team12.VeterinaryWebServices.repository.departmentRepository;
import Team12.VeterinaryWebServices.repository.storageRepository;
import Team12.VeterinaryWebServices.viewmodel.departmentVM;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class departmentService {

    private final departmentRepository departmentRepository;
    private final storageRepository storageRepository;

    public response getAllDepartments(){
        List<department> list = departmentRepository.findAll();
        if(list.isEmpty())
            return new response(custom.DEPARTMENT_NOT_FOUND);
        return new response(list.stream().map(departmentVM::from).toList(), HttpStatus.OK);
    }

    public response searchByString(String string){
        List<department> list = departmentRepository.searchDepartmentByString("%"+string+"%");
        if(list.isEmpty())
            return new response(custom.DEPARTMENT_NOT_FOUND);
        return new response(list.stream().map(departmentVM::from).toList(), HttpStatus.OK);
    }

    //Admin privilege:
    public response create(departmentBody request){

        storage s = new storage();
        storageRepository.save(s);

        department d = new department(
            request.getDepartmentName(),
            request.getAddress(),
            s
        );
        departmentRepository.save(d);

        return new response("Department created!",HttpStatus.OK);
    }

    public response update(departmentBody request){
        department d = departmentRepository.getDepartmentByID(request.getDepartmentID());
        if(d == null)
            return new response(custom.DEPARTMENT_NOT_FOUND);

        d.setDepartmentNAME(request.getDepartmentName());
        d.setAddress(request.getAddress());
        departmentRepository.save(d);
        return new response("Department updated!",HttpStatus.OK);
    }

    public response delete(Long departmentID){
        department d = departmentRepository.getDepartmentByID(departmentID);

        if(d == null)
            return new response(custom.DEPARTMENT_NOT_FOUND);
        
        departmentRepository.delete(d);
        return new response("Deparment deleted!",HttpStatus.OK);
    }
}
