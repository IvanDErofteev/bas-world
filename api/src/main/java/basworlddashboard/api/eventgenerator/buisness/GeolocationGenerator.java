package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.Geolocation;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class GeolocationGenerator {

    public List<Geolocation> generateGeolocation(long numberGeolocations, long numberSessions) {
        List<Geolocation> geolocations = new ArrayList<>();
        for(int i = 0; i < numberGeolocations; i++) {
            Geolocation geolocation = Geolocation.builder()
                    .geolocation_id((long) i+1)
                    .longitude(String.format("%.2f", Math.random() * 180 - 90))
                    .latitude(String.format("%.2f", Math.random() * 180 - 90))
                    .country(StringGenerator.generateString((int)(Math.random() * 31+5)))
                    .region(StringGenerator.generateString((int)(Math.random() * 31+5)))
                    .city(StringGenerator.generateString((int)(Math.random() * 21+5)))
                    .build();
            geolocations.add(geolocation);
        }
        return geolocations;
    }
}
