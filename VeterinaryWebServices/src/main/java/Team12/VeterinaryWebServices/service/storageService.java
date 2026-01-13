package Team12.VeterinaryWebServices.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import Team12.VeterinaryWebServices.error.custom;
import Team12.VeterinaryWebServices.error.response;
import Team12.VeterinaryWebServices.model.storage;
import Team12.VeterinaryWebServices.model.storage_items;
import Team12.VeterinaryWebServices.repository.storageRepository;
import Team12.VeterinaryWebServices.viewmodel.storageVM;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class storageService {
    
    private final storageRepository storageRepository;

    //Admin privileges:
    public response getAll(){
        List<storage> list = storageRepository.getAllStorages();
        if(list.isEmpty())
            return new response(custom.STORAGE_NOT_FOUND,HttpStatus.NOT_FOUND);
        return new response(list.stream().map(storageVM.storageDisplay::from).toList(),HttpStatus.OK);
    }

    public response getStorageItems(Long storageID){
        storage s = storageRepository.getStorageByID(storageID);
        if(s == null)
            return new response(custom.STORAGE_NOT_FOUND,HttpStatus.NOT_FOUND);

        List<storage_items> list = s.getStorage_items();
        return new response(list.stream().map(storageVM.storageItems::from).toList(),HttpStatus.OK);
    }
}
