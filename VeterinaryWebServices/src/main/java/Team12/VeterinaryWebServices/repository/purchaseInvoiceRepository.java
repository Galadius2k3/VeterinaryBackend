package Team12.VeterinaryWebServices.repository;

import Team12.VeterinaryWebServices.model.purchaseInvoice;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface purchaseInvoiceRepository extends JpaRepository<purchaseInvoice, Long> {
    @Query(value = "select i.* from purchase_invoice i order by i.created_date", nativeQuery = true)
    List<purchaseInvoice> getAllPurchaseInvoices();

    @Query(value = "select i.* from purchase_invoice i where i.userID = ?1 order by i.created_date", nativeQuery = true)
    List<purchaseInvoice> getAllUserPurchaseInvoices(Long accountID);

    @Query(value = "select i.* from purchase_invoice i where i.purchase_invoiceid = ?1", nativeQuery = true)
    purchaseInvoice getPurchaseInvoiceByID(Long invoiceID);

    @Query(value = "select i.* from purchase_invoice i where i.purchase_invoiceid = ?1 && i.userID = ?2", nativeQuery = true)
    purchaseInvoice getUserPurchaseInvoiceByID(Long invoiceID, Long accountID);
}
