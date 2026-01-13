package Team12.VeterinaryWebServices.dto.request;
import Team12.VeterinaryWebServices.interfaces.orderedValidation.*;
import jakarta.validation.GroupSequence;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@GroupSequence({registryBody.class, FirstOrder.class, SecondOrder.class, ThirdOrder.class})
public class registryBody {

    @NotEmpty(message = "Please enter your desired username!", groups = FirstOrder.class)
    @Size(min = 8, max = 20, message = "Must be between 8 - 20 characters!", groups = SecondOrder.class)
    @Pattern(regexp = "^[a-zA-Z0-9]\\w+$", message = "Invalid character!", groups = ThirdOrder.class)
    private String username;

    @NotEmpty(message = "Please enter your email!", groups = SecondOrder.class)
    @Email(regexp = "^[a-zA-Z0-9]+@[a-zA-Z0-9.-]+\\.(com|org)\\b.*", message = "Invalid email format!", groups = ThirdOrder.class)
    private String email;

    @NotEmpty(message = "Please enter your desired password!", groups = FirstOrder.class)
    @Size(min = 8, max = 20, message = "Must be between 8 - 20 characters!", groups = SecondOrder.class)
    @Pattern(regexp = "^[a-zA-Z0-9]\\w+$", message = "Invalid character!", groups = ThirdOrder.class)
    private String password;
}
