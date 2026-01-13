package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface departmentRepository extends JpaRepository <department, Long> {
    @Query(value = "select d.* from department d where d.departmentid = ?1",nativeQuery = true)
    department getDepartmentByID(Long departmentID);

    @Query(value = "select * from department d where (?1 is null or ?1 = '' or d.departmentname like ?1 or d.departmentaddress like ?1)", nativeQuery = true)
    List<department> searchDepartmentByString(String search);
}
