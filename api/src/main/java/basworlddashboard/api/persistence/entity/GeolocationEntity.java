package basworlddashboard.api.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
public class GeolocationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long geolocation_id;
    private String latitude;
    private String longitude;
    private String country;
    private String region;
    private String city;
}
