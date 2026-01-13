package Team12.VeterinaryWebServices.viewmodel;

import Team12.VeterinaryWebServices.model.item;
import java.util.List;

public record itemVM() {

    public record shopItem(Long itemID, String itemName, String itemIMAGE, String categoryName, double itemRating,
            long price) {
        public static shopItem from(item i) {
            return new shopItem(
                    i.getItemID(),
                    i.getItemNAME(),
                    i.getItemIMAGE(),
                    i.getCategory().getCategoryNAME(),
                    i.getItemRATING(),
                    i.getItemPRICE());
        }
    }

    public record itemDetail(Long itemID, String itemName, String itemDescription, String categoryName,
            double itemRating, long price, List<commentVM.itemComments> itemComments) {
        public static itemDetail from(item i) {
            return new itemDetail(
                    i.getItemID(),
                    i.getItemNAME(),
                    i.getCategory().getCategoryNAME(),
                    i.getItemDESCRIPTION(),
                    i.getItemRATING(),
                    i.getItemPRICE(),
                    i.getComments().stream().map(commentVM.itemComments::from).toList());
        }
    }
}
