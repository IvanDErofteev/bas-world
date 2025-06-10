package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.persistence.GeolocationRepository;
import basworlddashboard.api.persistence.entity.GeolocationEntity;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.locationtech.jts.geom.*;
import org.locationtech.jts.io.geojson.GeoJsonReader;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.*;

@Component
public class GeolocationGenerator {
    private final GeolocationRepository geolocationRepository;
    private final Map<String, Geometry> countryShapes = new HashMap<>();
    private final GeometryFactory geometryFactory = new GeometryFactory();
    private final Random random = new Random();

    // Predefined regions and cities for major European countries
    private static final Map<String, String[]> REGIONS = Map.of(
        "Netherlands", new String[]{"North Holland", "South Holland", "Utrecht", "Gelderland", "North Brabant"},
        "Germany", new String[]{"North Rhine-Westphalia", "Bavaria", "Baden-Württemberg", "Lower Saxony", "Hesse"},
        "Belgium", new String[]{"Flanders", "Wallonia", "Brussels"},
        "France", new String[]{"Île-de-France", "Hauts-de-France", "Auvergne-Rhône-Alpes", "Occitanie", "Nouvelle-Aquitaine"},
        "United Kingdom", new String[]{"England", "Scotland", "Wales", "Northern Ireland"},
        "Spain", new String[]{"Catalonia", "Madrid", "Andalusia", "Valencia", "Galicia"},
        "Italy", new String[]{"Lombardy", "Lazio", "Campania", "Sicily", "Veneto"},
        "Poland", new String[]{"Masovia", "Silesia", "Greater Poland", "Lesser Poland", "Łódź"},
        "Sweden", new String[]{"Stockholm", "Västra Götaland", "Skåne", "Östergötland", "Uppsala"},
        "Denmark", new String[]{"Capital Region", "Central Denmark", "North Denmark", "Zealand", "South Denmark"}
    );

    private static final Map<String, String[]> CITIES = Map.of(
        "Netherlands", new String[]{"Amsterdam", "Rotterdam", "The Hague", "Utrecht", "Eindhoven"},
        "Germany", new String[]{"Berlin", "Munich", "Hamburg", "Frankfurt", "Cologne"},
        "Belgium", new String[]{"Brussels", "Antwerp", "Ghent", "Bruges", "Liège"},
        "France", new String[]{"Paris", "Marseille", "Lyon", "Toulouse", "Nice"},
        "United Kingdom", new String[]{"London", "Manchester", "Birmingham", "Glasgow", "Liverpool"},
        "Spain", new String[]{"Barcelona", "Madrid", "Valencia", "Seville", "Zaragoza"},
        "Italy", new String[]{"Rome", "Milan", "Naples", "Turin", "Palermo"},
        "Poland", new String[]{"Warsaw", "Kraków", "Łódź", "Wrocław", "Poznań"},
        "Sweden", new String[]{"Stockholm", "Gothenburg", "Malmö", "Uppsala", "Västerås"},
        "Denmark", new String[]{"Copenhagen", "Aarhus", "Odense", "Aalborg", "Esbjerg"}
    );

    // Major city coordinates for each country
    private static final Map<String, List<Coordinate>> COUNTRY_COORDINATES = Map.of(
        "Netherlands", Arrays.asList(
            new Coordinate(4.9041, 52.3676), // Amsterdam
            new Coordinate(4.4777, 51.9244), // Rotterdam
            new Coordinate(4.3007, 52.0705), // The Hague
            new Coordinate(5.1214, 52.0907), // Utrecht
            new Coordinate(5.4792, 51.4416)  // Eindhoven
        ),
        "Germany", Arrays.asList(
            new Coordinate(13.4050, 52.5200), // Berlin
            new Coordinate(11.5761, 48.1372), // Munich
            new Coordinate(9.9937, 53.5511),  // Hamburg
            new Coordinate(8.6821, 50.1109),  // Frankfurt
            new Coordinate(6.9531, 50.9375)   // Cologne
        ),
        "Belgium", Arrays.asList(
            new Coordinate(4.3517, 50.8503), // Brussels
            new Coordinate(4.4035, 51.2195), // Antwerp
            new Coordinate(3.7174, 51.0543), // Ghent
            new Coordinate(3.2247, 51.2093), // Bruges
            new Coordinate(5.5737, 50.6333)  // Liège
        ),
        "France", Arrays.asList(
            new Coordinate(2.3522, 48.8566), // Paris
            new Coordinate(5.3698, 43.2965), // Marseille
            new Coordinate(4.8357, 45.7640), // Lyon
            new Coordinate(1.4442, 43.6047), // Toulouse
            new Coordinate(7.2619, 43.7102)  // Nice
        ),
        "United Kingdom", Arrays.asList(
            new Coordinate(-0.1276, 51.5074), // London
            new Coordinate(-2.2426, 53.4808), // Manchester
            new Coordinate(-1.8904, 52.4862), // Birmingham
            new Coordinate(-4.2518, 55.8642), // Glasgow
            new Coordinate(-2.9916, 53.4084)  // Liverpool
        ),
        "Spain", Arrays.asList(
            new Coordinate(-3.7038, 40.4168), // Madrid
            new Coordinate(2.1734, 41.3851),  // Barcelona
            new Coordinate(-0.3763, 39.4699), // Valencia
            new Coordinate(-5.9845, 37.3891), // Seville
            new Coordinate(-0.8873, 41.6488)  // Zaragoza
        ),
        "Italy", Arrays.asList(
            new Coordinate(12.4964, 41.9028), // Rome
            new Coordinate(9.1859, 45.4654),  // Milan
            new Coordinate(14.2681, 40.8518), // Naples
            new Coordinate(7.6869, 45.0703),  // Turin
            new Coordinate(13.3615, 38.1157)  // Palermo
        ),
        "Poland", Arrays.asList(
            new Coordinate(21.0122, 52.2297), // Warsaw
            new Coordinate(19.9445, 50.0647), // Kraków
            new Coordinate(19.4550, 51.7592), // Łódź
            new Coordinate(17.0333, 51.1079), // Wrocław
            new Coordinate(16.9252, 52.4064)  // Poznań
        ),
        "Sweden", Arrays.asList(
            new Coordinate(18.0686, 59.3293), // Stockholm
            new Coordinate(11.9746, 57.7089), // Gothenburg
            new Coordinate(13.0007, 55.6059), // Malmö
            new Coordinate(17.6389, 59.8586), // Uppsala
            new Coordinate(16.5515, 59.6162)  // Västerås
        ),
        "Denmark", Arrays.asList(
            new Coordinate(12.5683, 55.6761), // Copenhagen
            new Coordinate(10.2039, 56.1629), // Aarhus
            new Coordinate(10.3843, 55.4038), // Odense
            new Coordinate(9.9217, 57.0488),  // Aalborg
            new Coordinate(8.4577, 55.4703)   // Esbjerg
        )
    );

    public GeolocationGenerator(GeolocationRepository geolocationRepository) {
        this.geolocationRepository = geolocationRepository;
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

    public GeolocationEntity generate() {
        // Get a random country from our predefined list
        String country = getRandomElement(REGIONS.keySet().toArray(new String[0]));
        String region = getRandomElement(REGIONS.get(country));
        String city = getRandomElement(CITIES.get(country));

        // Generate coordinates within the country's borders
        Coordinate coord = generateCoordinateInCountry(country);
        
        GeolocationEntity geolocation = GeolocationEntity.builder()
            .latitude(String.format("%.6f", coord.y))
            .longitude(String.format("%.6f", coord.x))
            .country(country)
            .region(region)
            .city(city)
            .build();

        return geolocationRepository.save(geolocation);
    }

    private Coordinate generateCoordinateInCountry(String country) {
        Geometry countryGeometry = countryShapes.get(country);
        if (countryGeometry == null) {
            // Fallback to a random major city in the country
            return getRandomCityCoordinate(country);
        }

        Envelope envelope = countryGeometry.getEnvelopeInternal();
        int maxAttempts = 100;
        int attempts = 0;

        while (attempts < maxAttempts) {
            double x = envelope.getMinX() + random.nextDouble() * (envelope.getMaxX() - envelope.getMinX());
            double y = envelope.getMinY() + random.nextDouble() * (envelope.getMaxY() - envelope.getMinY());
            Coordinate coord = new Coordinate(x, y);
            Point point = geometryFactory.createPoint(coord);

            if (countryGeometry.contains(point)) {
                return coord;
            }
            attempts++;
        }

        // If we couldn't find a point inside the country after max attempts,
        // fallback to a random major city
        return getRandomCityCoordinate(country);
    }

    private Coordinate getRandomCityCoordinate(String country) {
        List<Coordinate> cityCoordinates = COUNTRY_COORDINATES.get(country);
        if (cityCoordinates == null || cityCoordinates.isEmpty()) {
            // If no city coordinates found, use a safe default for Europe
            return new Coordinate(4.9041, 52.3676); // Amsterdam as a safe default
        }
        return getRandomElement(cityCoordinates.toArray(new Coordinate[0]));
    }

    private <T> T getRandomElement(T[] array) {
        return array[(int) (Math.random() * array.length)];
    }
}
