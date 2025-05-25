package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.Geolocation;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.locationtech.jts.geom.*;
import org.locationtech.jts.io.geojson.GeoJsonReader;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.*;

@Component
public class GeolocationGenerator {

    private final Map<String, Geometry> countryShapes = new HashMap<>();
    private final GeometryFactory geometryFactory = new GeometryFactory();
    private final Random random = new Random();

    public GeolocationGenerator() {
        try {
            loadCountryShapes();
        } catch (Exception e) {
            System.err.println("Error initializing GeolocationGenerator: " + e.getMessage());
        }
    }

    private void loadCountryShapes() throws Exception {
        InputStream is = getClass().getResourceAsStream("/countries.geojson");

        if (is == null) {
            System.err.println("countries.geojson not found in resources.");
            return;
        }

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(is);
        GeoJsonReader geoJsonReader = new GeoJsonReader();

        for (JsonNode feature : root.get("features")) {
            JsonNode propertiesNode = feature.get("properties");
            if (propertiesNode == null) continue;

            JsonNode nameNode = propertiesNode.get("name");
            if (nameNode == null) continue;

            String countryName = nameNode.asText();
            String geometryStr = feature.get("geometry").toString();

            try {
                Geometry geometry = geoJsonReader.read(geometryStr);
                countryShapes.put(countryName, geometry);
            } catch (Exception e) {
                System.err.println("Invalid geometry for country: " + countryName + " - " + e.getMessage());
            }
        }
    }

    /**
     * Generate geolocations by picking random points globally and assigning country if inside one.
     * @param numberGeolocations how many geolocations to generate
     * @return list of generated Geolocation objects
     */
    public List<Geolocation> generateGeolocation(long numberGeolocations, long numberSessions) {
        List<Geolocation> geolocations = new ArrayList<>();
        long maxAttempts = numberGeolocations * 10; // Avoid infinite loops
        long attempts = 0;
        long idCounter = 1;

        if (countryShapes.isEmpty()) {
            System.err.println("No country shapes loaded. Cannot generate geolocations.");
            return geolocations;
        }

        while (geolocations.size() < numberGeolocations && attempts < maxAttempts) {
            attempts++;

            // Random global coordinate
            double lon = -180 + random.nextDouble() * 360; // -180 to 180
            double lat = -90 + random.nextDouble() * 180;  // -90 to 90
            Coordinate coord = new Coordinate(lon, lat);
            Point point = geometryFactory.createPoint(coord);

            // Check if point is inside any country
            String foundCountry = null;
            for (Map.Entry<String, Geometry> entry : countryShapes.entrySet()) {
                if (entry.getValue().contains(point)) {
                    foundCountry = entry.getKey();
                    break;
                }
            }

            if (foundCountry != null) {
                Geolocation geolocation = Geolocation.builder()
                        .geolocation_id(idCounter++)
                        .longitude(String.format("%.4f", coord.x))
                        .latitude(String.format("%.4f", coord.y))
                        .country(foundCountry)
                        .region(StringGenerator.generateString(random.nextInt(31) + 5))
                        .city(StringGenerator.generateString(random.nextInt(21) + 5))
                        .build();

                geolocations.add(geolocation);
            }
        }

        if (attempts >= maxAttempts) {
            System.err.println("Max attempts reached before generating all geolocations.");
        }

        return geolocations;
    }
}
