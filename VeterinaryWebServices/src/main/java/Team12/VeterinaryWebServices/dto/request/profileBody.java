package Team12.VeterinaryWebServices.dto.request;

import Team12.VeterinaryWebServices.interfaces.orderedValidation.*;
import jakarta.persistence.Column;
import jakarta.validation.GroupSequence;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@GroupSequence({profileBody.class, FirstOrder.class, SecondOrder.class, ThirdOrder.class})
public class profileBody {

    private String profileIMG;

    @NotEmpty(message = "Please enter your profile name!", groups = FirstOrder.class)
    @Size(min = 8, max = 20, message = "Must be between 10 - 50 characters!", groups = SecondOrder.class)
    @Pattern(regexp = "^[a-zA-Z0-9]+( [a-zA-Z0-9]+)*$", message = "Invalid character!", groups = ThirdOrder.class)
    private String profileNAME;

    @NotEmpty(message = "Please choose your gender!", groups = SecondOrder.class)
    @Pattern(regexp = "\\b(Male|Female)\\b", message = "Gender must be Male or Female!", groups = ThirdOrder.class)
    private String profileGENDER;

    @Column(name = "profileAGE")
    private int profileAGE;

    @NotEmpty(message = "Please enter your phone number!", groups = FirstOrder.class)
    @Pattern(regexp = "^[0-9]\\w+$" , message = "Phone must be number!", groups = SecondOrder.class)
    @Size(min = 10, max = 10, message = "Invalid number size!", groups = ThirdOrder.class)
    private String phone;
}
