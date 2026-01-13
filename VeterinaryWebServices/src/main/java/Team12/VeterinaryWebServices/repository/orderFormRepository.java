package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.orderForm;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface orderFormRepository extends JpaRepository<orderForm, Long> {
    @Query(value = "select o.* from order_form o order by o.ordereddate", nativeQuery = true)
    List<orderForm> getAllOrders();

    @Query(value = "select o.* from order_form o where o.orderid = ?1", nativeQuery = true)
    orderForm getOrderByID(Long orderID);
}
