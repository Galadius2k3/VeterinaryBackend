package Team12.VeterinaryWebServices.dto.request;

import lombok.Data;

@Data
public class serviceCommentBody {
    private String serviceCODE;
    private int serviceRating;
    private String content;
}
