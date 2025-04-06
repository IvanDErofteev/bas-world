package fontys.group.eventgenerator.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Device {
    private Long device_id;
    private Long session_id;
    private String type;
    private String vendor;
    private String model;
    private Long screen_width;
    private Long screen_height;
}
