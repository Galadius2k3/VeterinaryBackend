package Team12.VeterinaryWebServices.dto.request;

import Team12.VeterinaryWebServices.interfaces.orderedValidation;
import jakarta.persistence.Column;
import jakarta.validation.GroupSequence;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@GroupSequence({petBody.class, orderedValidation.FirstOrder.class, orderedValidation.SecondOrder.class, orderedValidation.ThirdOrder.class})
public class petBody {

    private Long petID;

    private String petIMAGE;

    @NotEmpty(message = "Please enter your pet name!", groups = orderedValidation.FirstOrder.class)
    @Size(min = 5, max = 20, message = "Must be between 5 - 20 characters!", groups = orderedValidation.ThirdOrder.class)
    @Pattern(regexp = "^[a-zA-Z0-9]+( [a-zA-Z0-9]+)*$", message = "Invalid character!", groups = orderedValidation.SecondOrder.class)
    private String petNAME;

    @NotEmpty(message = "Please choose your pet's gender!", groups = orderedValidation.FirstOrder.class)
    @Pattern(regexp = "\\b(Male|Female)\\b", message = "Gender must be Male or Female!", groups = orderedValidation.SecondOrder.class)
    private String petGENDER;

    @Column(name = "profileAGE")
    private int petAGE;

    @NotEmpty(message = "Please choose your pet's animal type!", groups = orderedValidation.FirstOrder.class)
    @Pattern(regexp = "\\b(Cat|Dog)\\b", message = "Gender must be Cat or Dog!", groups = orderedValidation.SecondOrder.class)
    private String animal;

    private String petSPECIE;
}
