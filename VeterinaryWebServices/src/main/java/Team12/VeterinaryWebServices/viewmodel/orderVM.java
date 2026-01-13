package Team12.VeterinaryWebServices.viewmodel;

import java.time.LocalDateTime;

import Team12.VeterinaryWebServices.model.department;
import Team12.VeterinaryWebServices.model.item;
import Team12.VeterinaryWebServices.model.orderDetails;
import Team12.VeterinaryWebServices.model.orderForm;

public record orderVM() {

    public record orderFORM (Long orderID, LocalDateTime dueDATE, LocalDateTime orderedDATE, String orderSTATUS, String username){
        public static orderFORM from (orderForm oF){
            return new orderFORM(
                oF.getOrderID(),
                oF.getDueDATE(),
                oF.getOrderedDATE(),
                oF.getOrderSTATUS().toString(),
                oF.getAccount().getUsername());
        }
    }

    public record orderDETAILS (String departmentNAME, Long storageID, Long itemID, String itemNAME, int itemQuantity){
        public static orderDETAILS from (orderDetails oD){
            department d = oD.getStorage().getDepartment();
            item item = oD.getItem();
            return new orderDETAILS(
                d !=  null ? d.getDepartmentNAME()  : "Storage exist without department!",
                oD.getStorage().getStorageID(),
                item.getItemID(),
                item.getItemNAME(),
                oD.getItemQUANTITY()
                );
        }
    }
}
