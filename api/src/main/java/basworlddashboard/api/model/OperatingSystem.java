package basworlddashboard.api.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OperatingSystem {
    private Long os_id;
    private Long session_id;
    private String name;
    private String version;
}
