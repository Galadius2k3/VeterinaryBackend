package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.storage;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface storageRepository extends JpaRepository<storage, Long> {
    @Query(value = "select s.* from storage s where s.storageid = ?1", nativeQuery = true)
    storage getStorageByID(Long storageID);

    @Query(value = "select s.* from storage s", nativeQuery = true)
    List<storage> getAllStorages();
}
