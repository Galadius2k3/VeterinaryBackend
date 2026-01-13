package Team12.VeterinaryWebServices.viewmodel;


import Team12.VeterinaryWebServices.model.department;

public record departmentVM (Long departmentID, String departmentNAME, String departmentADDRESS, Long storageID){
    public static departmentVM from (department d){
        return new departmentVM(
                d.getDepartmentID(),
                d.getDepartmentNAME(),
                d.getAddress(),
                d.getStorage().getStorageID()
        );
    }
}
