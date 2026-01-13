package Team12.VeterinaryWebServices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import Team12.VeterinaryWebServices.model.storage_items;
import Team12.VeterinaryWebServices.model.compositeKey.storage_itemsCK;

public interface storage_itemsRepository extends JpaRepository<storage_items,storage_itemsCK>{
    @Query(value = "select si.* from storage_items si where si.storageid = ?1 && si.itemid = ?2", nativeQuery = true)
    storage_items getSpecifiedStorage_item(Long storageID, Long itemID);
}
