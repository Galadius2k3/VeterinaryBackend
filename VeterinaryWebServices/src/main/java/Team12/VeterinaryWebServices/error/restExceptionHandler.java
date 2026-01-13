package Team12.VeterinaryWebServices.error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class restExceptionHandler {

    @ExceptionHandler(BindException.class)
    public ResponseEntity<?> handleBindException(BindingResult bindingResult) {

        Map<String,String> map = new HashMap<>();

        bindingResult.getFieldErrors().forEach(
                error -> map.put(error.getField(),error.getDefaultMessage())
        );

        response r = new response(map,HttpStatus.BAD_REQUEST);

        return new ResponseEntity<>(r,r.getStatus());
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<?> handleAuthenticationException(Exception ex){
        response r = new response("Account is not authenticated!", HttpStatus.UNAUTHORIZED);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<?> handleAuthorizationDeniedException(Exception ex){
        response r = new response("You don't have permission!", HttpStatus.FORBIDDEN);
        return new ResponseEntity<>(r,r.getStatus());
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<?> handleAccessDeniedException(Exception ex){
        response r = new response("Access denied!", HttpStatus.FORBIDDEN);
        return new ResponseEntity<>(r,r.getStatus());
    }
}
