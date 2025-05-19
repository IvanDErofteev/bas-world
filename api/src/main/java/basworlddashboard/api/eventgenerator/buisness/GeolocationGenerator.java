package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.Geolocation;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Component
public class GeolocationGenerator {

    private static final List<CountryData> COUNTRIES = List.of(
            new CountryData("Netherlands", 50.75, 53.5, 3.3, 7.2),
            new CountryData("Germany", 47.2, 55.1, 5.8, 15.0),
            new CountryData("France", 41.3, 51.1, -5.1, 9.6),
            new CountryData("Italy", 36.6, 47.1, 6.6, 18.5),
            new CountryData("Spain", 36.0, 43.8, -9.3, 3.3),
            new CountryData("Poland", 49.0, 54.8, 14.1, 24.1),
            new CountryData("Sweden", 55.2, 69.1, 11.1, 23.0),
            new CountryData("Norway", 57.9, 71.2, 4.1, 31.0),
            new CountryData("Belgium", 49.5, 51.5, 2.5, 6.4),
            new CountryData("Austria", 46.4, 49.0, 9.5, 17.2),
            new CountryData("Switzerland", 45.8, 47.8, 5.9, 10.5),
            new CountryData("Portugal", 36.9, 42.2, -9.5, -6.2),
            new CountryData("Denmark", 54.5, 57.8, 8.1, 12.7),
            new CountryData("Czech Republic", 48.5, 51.1, 12.1, 18.9),
            new CountryData("Finland", 59.8, 70.0, 20.6, 31.6),
            new CountryData("Ireland", 51.4, 55.4, -10.5, -5.3),
            new CountryData("Greece", 35.0, 41.7, 19.3, 28.2),
            new CountryData("Romania", 43.5, 48.3, 20.2, 29.6),
            new CountryData("Hungary", 45.7, 48.6, 16.0, 22.9),
            new CountryData("Bulgaria", 41.2, 44.2, 22.3, 28.6)
    );

    private static class CountryData {
        String name;
        double minLat, maxLat;
        double minLon, maxLon;

        public CountryData(String name, double minLat, double maxLat, double minLon, double maxLon) {
            this.name = name;
            this.minLat = minLat;
            this.maxLat = maxLat;
            this.minLon = minLon;
            this.maxLon = maxLon;
        }

        public double randomLat() {
            return minLat + Math.random() * (maxLat - minLat);
        }

        public double randomLon() {
            return minLon + Math.random() * (maxLon - minLon);
        }
    }

    public List<Geolocation> generateGeolocation(long numberGeolocations, long numberSessions) {
        List<Geolocation> geolocations = new ArrayList<>();
        for (int i = 0; i < numberGeolocations; i++) {
            CountryData country = COUNTRIES.get((int) (Math.random() * COUNTRIES.size()));

            Geolocation geolocation = Geolocation.builder()
                    .geolocation_id((long) i + 1)
                    .longitude(String.format("%.2f", country.randomLon()))
                    .latitude(String.format("%.2f", country.randomLat()))
                    .country(country.name)
                    .region(StringGenerator.generateString((int) (Math.random() * 31 + 5)))
                    .city(StringGenerator.generateString((int) (Math.random() * 21 + 5)))
                    .build();

            geolocations.add(geolocation);
        }
        return geolocations;
    }
}
