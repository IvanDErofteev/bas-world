package basworlddashboard.api.business.impl;

import basworlddashboard.api.business.GeolocationService;
import basworlddashboard.api.model.Geolocation;
import basworlddashboard.api.persistence.GeolocationRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class GeolocationServiceImpl implements GeolocationService {
    GeolocationRepository geolocationRepository;

    @Override
    public List<Geolocation> getAllGeolocations() {
        return geolocationRepository.findAll();
    }

    @Override
    public Optional<Geolocation> getGeolocationById(Long id) {
        return geolocationRepository.findById(id);
    }

    @Override
    public Geolocation createGeolocation(Geolocation geolocation) {
        return geolocationRepository.save(geolocation);
    }

    @Override
    public Geolocation updateGeolocation(Geolocation updatedGeolocation) {
        return geolocationRepository.findById(updatedGeolocation.getGeolocation_id())
                .map(geolocation -> {
                    geolocation.setSession_id(updatedGeolocation.getSession_id());
                    geolocation.setLatitude(updatedGeolocation.getLatitude());
                    geolocation.setLongitude(updatedGeolocation.getLongitude());
                    geolocation.setCountry(updatedGeolocation.getCountry());
                    geolocation.setRegion(updatedGeolocation.getRegion());
                    geolocation.setCity(updatedGeolocation.getCity());
                    return geolocationRepository.save(geolocation);
                })
                .orElseThrow(() ->
                        new RuntimeException("Geolocation not found with id: " + updatedGeolocation.getGeolocation_id()));
    }


    @Override
    public void deleteGeolocation(Long id) {
        geolocationRepository.deleteById(id);
    }
}
