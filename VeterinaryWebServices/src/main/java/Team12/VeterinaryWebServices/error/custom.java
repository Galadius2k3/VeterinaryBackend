package Team12.VeterinaryWebServices.error;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum custom {

    USER_NOT_FOUND(10001,"We can't find the user you are looking for!", HttpStatus.NOT_FOUND),
    USER_ALREADY_EXIST(10002,"The user already existed!", HttpStatus.CONFLICT),

    PROFILE_ALREADY_EXIST(20003,"This user already had a profile!", HttpStatus.CONFLICT),
    PROFILE_DOES_NOT_EXIST(20004,"This user doesn't have a profile!", HttpStatus.CONFLICT),

    ITEM_NOT_FOUND(30004,"We can't find the item you are looking for!",HttpStatus.NOT_FOUND),

    SERVICE_NOT_FOUND(40004,"We can't find the service you are looking for!",HttpStatus.NOT_FOUND),
    SERVICE_ALREADY_EXIST(40002,"The service already existed!",HttpStatus.CONFLICT),
    SERVICERATINGS_NOT_FOUND(40003,"No ratings for this service code!",HttpStatus.NOT_FOUND),

    NOT_YOUR_PET(50001,"This is not your pet!",HttpStatus.CONFLICT),
    NO_PET_FOUND(50004,"We can't find the pet you are looking for!",HttpStatus.NOT_FOUND),
    YOU_NO_PET(50003,"You have no pet!",HttpStatus.NOT_FOUND),

    APPOINTMENT_NOT_FOUND(60004,"We can't find the appointment you are looking for!",HttpStatus.NOT_FOUND),

    DEPARTMENT_NOT_FOUND(70004,"We can't find the department you are looking for!",HttpStatus.NOT_FOUND),

    STORAGE_NOT_FOUND(80004,"We can't find the storage you are looking for!",HttpStatus.NOT_FOUND),

    CATEGORY_NOT_FOUND(90004,"We can't find the category you are looking for!",HttpStatus.NOT_FOUND);

    private final int code;
    private final String message;
    private final HttpStatus status;

    custom(int code, String message, HttpStatus status){
        this.code = code;
        this.message = message;
        this.status = status;
    }
}
