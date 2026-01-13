package Team12.VeterinaryWebServices.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import Team12.VeterinaryWebServices.dto.request.orderBody;
import Team12.VeterinaryWebServices.dto.request.orderDetailsBody;
import Team12.VeterinaryWebServices.error.custom;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.model.item;
import Team12.VeterinaryWebServices.model.orderDetails;
import Team12.VeterinaryWebServices.model.orderForm;
import Team12.VeterinaryWebServices.model.storage;
import Team12.VeterinaryWebServices.model.storage_items;
import Team12.VeterinaryWebServices.repository.accountRepository;
import Team12.VeterinaryWebServices.repository.itemRepository;
import Team12.VeterinaryWebServices.repository.orderDetailsRepository;
import Team12.VeterinaryWebServices.repository.orderFormRepository;
import Team12.VeterinaryWebServices.repository.storageRepository;
import Team12.VeterinaryWebServices.repository.storage_itemsRepository;
import Team12.VeterinaryWebServices.viewmodel.orderVM;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class orderService {
    private final orderFormRepository orderFormRepository;
    private final orderDetailsRepository orderDetailsRepository;
    private final storage_itemsRepository storage_itemsRepository;
    private final accountRepository accountRepository;
    private final storageRepository storageRepository;
    private final itemRepository itemRepository;

    //Admin:
    public response createOrderForm(orderBody request){

        SecurityContext contextHolder = SecurityContextHolder.getContext();
        if(contextHolder != null)
        {
            orderForm oF = new orderForm(accountRepository.getByUserID(Long.valueOf(contextHolder.getAuthentication().getName())), request.getDueDATE());
            orderFormRepository.save(oF);

            for(orderDetailsBody oDB : request.getList())
            {
                storage s = storageRepository.getStorageByID(oDB.getStorageID());
                item i = itemRepository.getItemByID(oDB.getItemID());
                
                if(s == null){
                    orderFormRepository.delete(oF);
                    return new response("Storage with id " + oDB.getStorageID() + " doesn't exist!",HttpStatus.NOT_FOUND);
                }

                if(i == null){
                    orderFormRepository.delete(oF);
                    return new response("Item with id " + oDB.getItemID() + " doesn't exist!",HttpStatus.NOT_FOUND);
                }
                
                orderDetails oD = new orderDetails(oF,s,i,oDB.getItemQUANTITY());
                orderDetailsRepository.save(oD);

                storage_items storage_items = storage_itemsRepository.getSpecifiedStorage_item(s.getStorageID(),i.getItemID());
                if(storage_items == null)
                {
                    storage_items si = new storage_items(s,i,oD.getItemQUANTITY());
                    storage_itemsRepository.save(si);
                }
                else
                {
                    storage_items.setItemQUANTITY(storage_items.getItemQUANTITY()+oD.getItemQUANTITY());
                    storage_itemsRepository.save(storage_items);

                }
            }
            return new response("Order created!",HttpStatus.OK);
        }
        return new response(custom.USER_NOT_FOUND);
    }

    public response getAllOrders(){
        List<orderForm> list = orderFormRepository.getAllOrders();
        return new response(list.stream().map(orderVM.orderFORM::from),HttpStatus.OK);
    }

    public response getOrderDetailsByID(Long orderID){
        orderForm oF = orderFormRepository.getOrderByID(orderID);
        if(oF == null)
            return new response("Order not found!",HttpStatus.NOT_FOUND);
        List<orderDetails> list = oF.getOrderDetails();
        return new response(list.stream().map(orderVM.orderDETAILS::from),HttpStatus.OK);
    }
}
