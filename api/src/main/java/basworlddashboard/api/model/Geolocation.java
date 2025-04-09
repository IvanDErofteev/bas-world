package basworlddashboard.api.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Geolocation {
    private Long geolocation_id;
    private Long session_id;
    private String latitude;
    private String longitude;
    private String country;
    private String region;
    private String city;
}
