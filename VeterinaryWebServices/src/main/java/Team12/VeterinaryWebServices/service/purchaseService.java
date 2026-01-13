package Team12.VeterinaryWebServices.service;

import java.util.List;

import org.springframework.boot.actuate.autoconfigure.observation.ObservationProperties.Http;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import Team12.VeterinaryWebServices.dto.request.purchaseBody;
import Team12.VeterinaryWebServices.dto.request.purchaseItemBody;
import Team12.VeterinaryWebServices.enums.roleEnum;
import Team12.VeterinaryWebServices.error.custom;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.model.account;
import Team12.VeterinaryWebServices.model.item;
import Team12.VeterinaryWebServices.model.orderDetails;
import Team12.VeterinaryWebServices.model.purchaseDetails;
import Team12.VeterinaryWebServices.model.purchaseInvoice;
import Team12.VeterinaryWebServices.repository.accountRepository;
import Team12.VeterinaryWebServices.repository.itemRepository;
import Team12.VeterinaryWebServices.repository.orderDetailsRepository;
import Team12.VeterinaryWebServices.repository.purchaseDetailsRepository;
import Team12.VeterinaryWebServices.repository.purchaseInvoiceRepository;
import Team12.VeterinaryWebServices.viewmodel.purchaseVM;
import Team12.VeterinaryWebServices.viewmodel.orderVM.orderDETAILS;
import Team12.VeterinaryWebServices.viewmodel.purchaseVM.purchaseDETAILS;

import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class purchaseService {
    
    private final accountRepository accountRepository;
    private final itemRepository itemRepository;
    private final purchaseInvoiceRepository purchaseInvoiceRepository;
    private final purchaseDetailsRepository purchaseDetailsRepository;

    //User:
    public response purchaseItems (purchaseBody request){
        SecurityContext contextHolder = SecurityContextHolder.getContext();
        account a = accountRepository.getByUserID(Long.valueOf(contextHolder.getAuthentication().getName()));
        if(a != null)
        {
            purchaseInvoice pI = new purchaseInvoice(a,request.getTotal(),request.getPaymentMethod());
            purchaseInvoiceRepository.save(pI);

            for(purchaseItemBody pIB : request.getListItems())
            {
                item i = itemRepository.getItemByID(pIB.getItemID());
                if(i == null)
                {
                    purchaseInvoiceRepository.delete(pI);
                    return new response("Item with id " + pIB.getItemID() + " doesn't exist!",HttpStatus.NOT_FOUND);
                }

                purchaseDetails pD = new purchaseDetails(pI, i, pIB.getItemQUANTITY());
                purchaseDetailsRepository.save(pD);
            }

            return new response("Items purchased success!",HttpStatus.OK);
        }
        return new response(custom.USER_NOT_FOUND);
    }

    public response getUserPurchases()
    {
        SecurityContext contextHolder = SecurityContextHolder.getContext();
        List<purchaseInvoice> list = purchaseInvoiceRepository.getAllUserPurchaseInvoices(Long.valueOf(contextHolder.getAuthentication().getName()));
        return new response(list.stream().map(purchaseVM.purchaseInvoices::from).toList(),HttpStatus.OK);
    }

    public response getUserPurchaseDetailsByInvoiceID(Long invoiceID){
        SecurityContext contextHolder = SecurityContextHolder.getContext();
        purchaseInvoice pI = purchaseInvoiceRepository.getUserPurchaseInvoiceByID(invoiceID,Long.valueOf(contextHolder.getAuthentication().getName()));
        if(pI == null)
            return new response("Invoice not found!",HttpStatus.NOT_FOUND);
        List<purchaseDetails> list = pI.getPurchaseDetails();
        return new response(list.stream().map(purchaseVM.purchaseDETAILS::from).toList(),HttpStatus.OK);
    }

    //Admin:
    public response getAllPurchaseHistory(){
        List<purchaseInvoice> list = purchaseInvoiceRepository.getAllPurchaseInvoices();
        return new response(list.stream().map(purchaseVM.purchaseInvoices::from).toList(),HttpStatus.OK);
    }

    public response getPurchaseDetailsByInvoiceID(Long invoiceID){
        purchaseInvoice pI = purchaseInvoiceRepository.getPurchaseInvoiceByID(invoiceID);
        if(pI == null)
            return new response("Invoice not found!",HttpStatus.NOT_FOUND);
        List<purchaseDetails> list = pI.getPurchaseDetails();
        return new response(list.stream().map(purchaseVM.purchaseDETAILS::from).toList(),HttpStatus.OK);
    }
    
}
