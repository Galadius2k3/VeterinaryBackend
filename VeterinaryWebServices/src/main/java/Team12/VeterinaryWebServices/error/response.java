package Team12.VeterinaryWebServices.error;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class response {

    private HttpStatus status;
    private int code;
    private Object returned;

    public response(Object returned, HttpStatus status){
        this.status = status;
        this.code = status.value();
        this.returned = returned;
    }

    public response(custom customError){
        this.status = customError.getStatus();
        this.code = customError.getCode();
        this.returned = customError.getMessage();
    }

    public void set(Object returned, HttpStatus status){
        this.status = status;
        this.code = status.value();
        this.returned = returned;
    }
}
