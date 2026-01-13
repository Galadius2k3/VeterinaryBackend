package Team12.VeterinaryWebServices.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

@Data
public class bookApmBody {
    private Long petID;
    private Long departmentID;
    @JsonFormat(pattern="yyyy-MM-dd-HH-mm-ss")
    private LocalDateTime dateTime;
    private List<String> servicesCODE;
}
