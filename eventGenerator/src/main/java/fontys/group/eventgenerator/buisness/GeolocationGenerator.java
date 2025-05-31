package fontys.group.eventgenerator.buisness;

import fontys.group.eventgenerator.domain.Geolocation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GeolocationGenerator {

    public List<Geolocation> generateGeolocation(long numberGeolocations, long numberSessions) {
        List<Geolocation> geolocations = new ArrayList<>();
        List<String> longitudes = Arrays.asList("52.378501", "51.437131", "48.856613", "50.110924", "41.902782", "40.416775", "59.329323", "55.755825", "60.169856", "50.075539", "45.464664", "53.349805", "52.520008", "47.497913", "38.722252", "37.983810", "43.710173", "59.913869", "46.948090", "48.208174", "35.899720", "42.697708", "47.376887", "45.815010", "50.087465", "39.074208", "44.426767", "35.689197", "46.056947", "51.165691");
        List<String> latitudes = Arrays.asList("4.869106", "5.478447", "2.352222", "8.682127", "12.496366", "-3.703790", "18.068581", "37.617298", "24.938379", "14.437800", "9.190347", "-6.260310", "13.404954", "19.040236", "-9.139337", "23.727539", "7.261953", "10.752245", "7.447444", "16.373819", "14.518600", "23.321867", "8.541694", "15.981919", "14.421254", "21.824312", "26.102538", "33.979759", "14.505751", "10.451526");
        List<String> cities = Arrays.asList("Amsterdam", "Eindhoven", "Paris", "Frankfurt", "Rome", "Madrid", "Stockholm", "Moscow", "Helsinki", "Prague", "Milan", "Dublin", "Berlin", "Budapest", "Lisbon", "Athens", "Nice", "Oslo", "Bern", "Vienna", "Valletta", "Sofia", "Zurich", "Zagreb", "Karlovy Vary", "Heraklion", "Bucharest", "Nicosia", "Ljubljana", "Germany (Central)");
        List<String> countries = Arrays.asList("Netherlands", "Netherlands", "France", "Germany", "Italy", "Spain", "Sweden", "Russia", "Finland", "Czech Republic", "Italy", "Ireland", "Germany", "Hungary", "Portugal", "Greece", "France", "Norway", "Switzerland", "Austria", "Malta", "Bulgaria", "Switzerland", "Croatia", "Czech Republic", "Greece", "Romania", "Cyprus", "Slovenia", "Germany");
        List<String> regions = Arrays.asList("North Holland", "North Brabant", "Île-de-France", "Hesse", "Lazio", "Community of Madrid", "Stockholm County", "Moscow Oblast", "Uusimaa", "Prague Region", "Lombardy", "Leinster", "Berlin", "Central Hungary", "Lisbon District", "Attica", "Provence-Alpes-Côte d'Azur", "Oslo County", "Canton of Bern", "Vienna", "South Eastern Region", "Sofia City Province", "Zurich Canton", "Zagreb County", "Karlovy Vary Region", "Crete", "Bucharest Municipality", "Nicosia District", "Central Slovenia", "Federal Republic");
        int location = (int)(Math.random() * cities.size());
        for(int i = 0; i < numberGeolocations; i++) {
            Geolocation geolocation = Geolocation.builder()
                    .geolocation_id((long) i+1)
                    .session_id((long)(Math.random() * numberSessions + 1))
                    .longitude(longitudes.get(location))
                    .latitude(latitudes.get(location))
                    .country(countries.get(location))
                    .region(regions.get(location))
                    .city(cities.get(location))
                    .build();
            geolocations.add(geolocation);
        }
        return geolocations;
    }
}
