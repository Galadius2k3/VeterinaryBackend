package Team12.VeterinaryWebServices.dto.request;

import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

@Data
public class orderBody {
    private LocalDateTime dueDATE;
    private List<orderDetailsBody> list;
}
