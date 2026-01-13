package Team12.VeterinaryWebServices.service;

import Team12.VeterinaryWebServices.dto.request.itemBody;
import Team12.VeterinaryWebServices.error.custom;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.model.category;
import Team12.VeterinaryWebServices.model.item;
import Team12.VeterinaryWebServices.repository.categoryRepository;
import Team12.VeterinaryWebServices.repository.itemRepository;
import Team12.VeterinaryWebServices.viewmodel.itemVM;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class itemService {

    private final itemRepository itemRepository;
    private final categoryRepository categoryRepository;

    public response displayShop(String search, String categoryCode){
        List<item> list = itemRepository.getAllItemByCondition("%"+search+"%",categoryCode);
        if (list.isEmpty())
            return new response(custom.ITEM_NOT_FOUND);
        return new response(list.stream().map(itemVM.shopItem::from).toList(), HttpStatus.OK);
    }

    public response getItemDetail(Long itemID){
        item i = itemRepository.getItemByID(itemID);
        if(i != null)
            return new response(itemVM.itemDetail.from(i),HttpStatus.OK);
        else
            return new response(custom.ITEM_NOT_FOUND);
    }

    public response getRandom(){
        List<item> list = itemRepository.getRandomItems();
        if(list.isEmpty())
            return new response(custom.ITEM_NOT_FOUND);
        return new response(list.stream().map(itemVM.shopItem::from).toList(),HttpStatus.OK);
    }

    //Admin privilege:
    public response create(itemBody request){

        category c = categoryRepository.getCategoryByCODE(request.getCategoryCODE());
        if(c != null)
        {
            item i = new item(
                c,
                request.getItemNAME(),
                request.getItemIMAGE(),
                request.getItemDESCRIPTION(),
                request.getItemPRICE(),
                request.isItemSHOWN() ? true : false
                );
            itemRepository.save(i);
            return new response("Item created!",HttpStatus.OK);
        }
        return new response("Category doesn't exist!",HttpStatus.CONFLICT);
    }

    public response update(itemBody request){
        item i = itemRepository.getItemByID(request.getItemID());
        if(i == null)
            return new response(custom.ITEM_NOT_FOUND);

        category c = categoryRepository.getCategoryByCODE(request.getCategoryCODE());
        if(c == null)
            return new response(custom.CATEGORY_NOT_FOUND);

        i.setCategory(c);
        i.setItemNAME(request.getItemNAME());
        i.setItemIMAGE(request.getItemIMAGE());
        i.setItemDESCRIPTION(request.getItemDESCRIPTION());
        i.setItemPRICE(request.getItemPRICE());
        i.setItemSHOWN(request.isItemSHOWN());
        itemRepository.save(i);

        return new response("Item updated!",HttpStatus.OK);
    }

    public response delete(Long itemID){
        item i = itemRepository.getItemByID(itemID);
        if(i == null)
            return new response(custom.ITEM_NOT_FOUND);

        itemRepository.delete(i);
        return new response("Item deleted!",HttpStatus.OK);
    }
}
