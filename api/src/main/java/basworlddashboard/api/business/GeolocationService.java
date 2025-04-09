package basworlddashboard.api.business;

import basworlddashboard.api.model.Geolocation;

import java.util.List;
import java.util.Optional;

public interface GeolocationService {
    List<Geolocation> getAllGeolocations();
    Optional<Geolocation> getGeolocationById(Long id);
    Geolocation createGeolocation(Geolocation geolocation);
    Geolocation updateGeolocation(Geolocation updatedGeolocation);
    void deleteGeolocation(Long id);
}
