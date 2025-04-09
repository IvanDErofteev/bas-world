package basworlddashboard.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "geolocations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Geolocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long geolocation_id;
    private Long session_id;
    private String latitude;
    private String longitude;
    private String country;
    private String region;
    private String city;
}
