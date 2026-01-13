package Team12.VeterinaryWebServices.viewmodel;

import Team12.VeterinaryWebServices.model.storage;
import Team12.VeterinaryWebServices.model.storage_items;

public record storageVM() {

    public record storageDisplay(Long storageID, Long departmentID, String departmentNAME,String departmentAddress) {
        public static storageDisplay from (storage s){
            return new storageDisplay(
                s.getStorageID(),
                s.getDepartment().getDepartmentID(),
                s.getDepartment().getDepartmentNAME().isEmpty() ? "Not linked!" : s.getDepartment().getDepartmentNAME(),
                s.getDepartment().getAddress().isEmpty() ? "Not linked!" : s.getDepartment().getAddress()
                );
        }
    }

    public record storageItems(Long itemID, String itemName, String categoryName,long price,int quantity){
        public static storageItems from (storage_items sI){
            return new storageItems(
                sI.getItem().getItemID(),
                sI.getItem().getItemNAME(),
                sI.getItem().getCategory().getCategoryNAME(),
                sI.getItem().getItemPRICE(),
                sI.getItemQUANTITY()
                );
        }
    }

    // public record storageOrders(Long orderID, Date orderDATE, Date dueDATE,int quantity){
    //     public static storageItems from (storage_items sI){
    //         return new storageItems(
    //             sI.getItem().getItemID(),
    //             sI.getItem().getItemNAME(),
    //             sI.getItem().getCategory().getCategoryNAME(),
    //             sI.getItem().getItemPRICE(),
    //             sI.getItemQUANTITY()
    //             );
    //     }
    // }
}
