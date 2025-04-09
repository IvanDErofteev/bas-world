package basworlddashboard.api.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Engine {
    private Long engine_id;
    private Long session_id;
    private String name;
    private String version;
}
