package fontys.group.eventgenerator.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Geolocation {
    private Long geolocation_id;
    private Long session_id;
    private String latitude;
    private String longitude;
    private String country;
    private String region;
    private String city;
}
