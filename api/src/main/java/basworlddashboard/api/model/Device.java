package basworlddashboard.api.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Device {
    private Long device_id;
    private Long session_id;
    private String type;
    private String vendor;
    private String model;
    private Long screen_width;
    private Long screen_height;
}
