package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface itemRepository extends JpaRepository<item, Long> {
    @Query(value = "select i.* from item i where i.itemid = ?1", nativeQuery = true)
    item getItemByID (Long itemID);

    @Query(value = "select * from item i where (?1 is null or ?1 = '' or i.itemname like ?1) and (?2 is null or ?2 = '' or i.categorycode = ?2)", nativeQuery = true)
    List<item> getAllItemByCondition (String search, String categoryCode);

    @Query(value = "select * from item i order by rand() limit 10 ", nativeQuery = true)
    List<item> getRandomItems ();
}
