package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.Page;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class PageGenerator {

private static final String[] VEHICLE_TYPES = {
        "tractorhead", "truck", "light-commercial-vehicle", "construction-equipment",
        "semi-trailer", "trailer", "farm-equipment"
};

// Vehicle type specific data
private static final String[] TRACTORHEAD_BRANDS = {
        "daf", "mercedes", "man", "volvo", "scania", "renault", "iveco"
};

private static final String[] TRUCK_BRANDS = {
        "daf", "mercedes", "man", "volvo", "scania", "renault", "iveco", "ford", "isuzu"
};

private static final String[] LCV_BRANDS = {
        "mercedes", "ford", "volkswagen", "iveco", "renault", "peugeot", "citroen", "fiat", "opel"
};

private static final String[] CONSTRUCTION_BRANDS = {
        "caterpillar", "komatsu", "volvo", "liebherr", "hitachi", "doosan", "case", "jcb", "kubota"
};

private static final String[] TRAILER_BRANDS = {
        "schmitz", "krone", "kogel", "wielton", "fruehauf", "pacton", "nooteboom", "goldhofer"
};

private static final String[] FARM_BRANDS = {
        "john-deere", "case-ih", "new-holland", "fendt", "massey-ferguson", "claas", "deutz-fahr", "kubota"
};

// Models for each category
private static final String[] TRACTORHEAD_MODELS = {
        "xf", "cf", "actros", "arocs", "tgx", "tga", "fh", "fm", "r", "s", "premium", "stralis"
};

private static final String[] TRUCK_MODELS = {
        "cf", "lf", "atego", "axor", "tgl", "tgm", "fe", "fl", "p", "g", "midlum", "eurocargo", "transit"
};

private static final String[] LCV_MODELS = {
        "sprinter", "vito", "transit", "custom", "crafter", "transporter", "daily", "master", "trafic", "boxer", "ducato", "vivaro"
};

private static final String[] CONSTRUCTION_MODELS = {
        "320", "330", "349", "374", "pc210", "pc290", "ec220", "ec380", "dx225", "cx210", "580", "444", "u35"
};

private static final String[] TRAILER_MODELS = {
        "scs24", "profi-liner", "cargo-bull", "ns24", "oncrk24", "multitrailer", "osds", "lowloader"
};

private static final String[] FARM_MODELS = {
        "6r", "8r", "magnum", "optum", "t7", "930", "936", "7250r", "m135", "lexion", "5090m"
};

private static final String[] HORSEPOWER_RANGES = {
        // Wide range to cover all vehicle types
        "75", "90", "110", "130", "150", "180", "220", "250", "280", "310", "340", "370", "400",
        "420", "440", "450", "460", "480", "490", "500", "520", "540", "580", "730", "770"
};

private static final String[] CONFIGURATIONS = {
        "4x2", "4x4", "6x2", "6x4", "8x2", "8x4", "8x6"
};

private static final String[] BODY_TYPES = {
        // General types
        "chassis", "closed", "tipper", "flatbed", "crane", "container", "garbage-truck",
        "concrete-mixer", "car-transporter", "refrigerated", "curtainside", "box",
        // Trailer specific
        "lowloader", "flatbed-trailer", "curtainside-trailer", "tank-trailer", "car-carrier-trailer",
        // Construction specific
        "excavator", "wheel-loader", "bulldozer", "dump-truck", "crane-truck",
        // Farm specific
        "tractor", "combine-harvester", "forage-harvester", "sprayer", "plough"
};

private static final String[] YEARS = {
        "2018", "2019", "2020", "2021", "2022", "2023", "2024", "2025"
};

private final Random random = new Random();

public List<Page> generatePage(long numberPages) {
    List<Page> pages = new ArrayList<>();

    for (int i = 0; i < numberPages; i++) {
        // Get a random type
        String vehicleType = getRandomElement(VEHICLE_TYPES);

        // Select appropriate brands and models based on vehicle type
        String brand = getBrandForVehicleType(vehicleType);
        String model = getModelForVehicleType(vehicleType);
        String bodyType = getBodyTypeForVehicleType(vehicleType);

        String year = getRandomElement(YEARS);
        String configuration = getRandomElement(CONFIGURATIONS);

        // Some vehicle types don't use horsepower (like trailers)
        String horsepower = shouldIncludeHorsepower(vehicleType) ?
                getRandomElement(HORSEPOWER_RANGES) : null;


        long referenceNumber = 70000000L + random.nextInt(9999999);


        String title = createTitleForVehicleType(vehicleType, brand, model, horsepower, configuration, bodyType, year);

        // Create URL slug from vehicle details
        String urlSlug = createUrlSlug(vehicleType, brand, model, year, configuration, referenceNumber);

        // Build the actual URL
        String vehicleUrl = "https://www.basworld.com/vehicles/used/" + urlSlug;

        // Generate realistic design size (keeping original random generation)
        String designSize = StringGenerator.generateString((int)(Math.random() * 30 + 8));

        Page page = Page.builder()
                .page_id((long) i + 1)
                .title(title)
                .url(vehicleUrl)
                .canonical_url(vehicleUrl)
                .design_size(designSize)
                .build();

        pages.add(page);
    }

    return pages;
}

private String getBrandForVehicleType(String vehicleType) {
    switch (vehicleType) {
        case "tractorhead": return getRandomElement(TRACTORHEAD_BRANDS);
        case "truck": return getRandomElement(TRUCK_BRANDS);
        case "light-commercial-vehicle": return getRandomElement(LCV_BRANDS);
        case "construction-equipment": return getRandomElement(CONSTRUCTION_BRANDS);
        case "semi-trailer":
        case "trailer": return getRandomElement(TRAILER_BRANDS);
        case "farm-equipment": return getRandomElement(FARM_BRANDS);
        default: return getRandomElement(TRUCK_BRANDS);
    }
}

private String getModelForVehicleType(String vehicleType) {
    switch (vehicleType) {
        case "tractorhead": return getRandomElement(TRACTORHEAD_MODELS);
        case "truck": return getRandomElement(TRUCK_MODELS);
        case "light-commercial-vehicle": return getRandomElement(LCV_MODELS);
        case "construction-equipment": return getRandomElement(CONSTRUCTION_MODELS);
        case "semi-trailer":
        case "trailer": return getRandomElement(TRAILER_MODELS);
        case "farm-equipment": return getRandomElement(FARM_MODELS);
        default: return getRandomElement(TRUCK_MODELS);
    }
}

private String getBodyTypeForVehicleType(String vehicleType) {
    switch (vehicleType) {
        case "tractorhead": return random.nextBoolean() ? "chassis" : "sleeper-cab";
        case "truck": return getRandomElement(new String[]{"closed", "tipper", "flatbed", "crane", "container", "garbage-truck", "concrete-mixer"});
        case "light-commercial-vehicle": return getRandomElement(new String[]{"closed", "chassis", "tipper", "refrigerated", "box"});
        case "construction-equipment": return getRandomElement(new String[]{"excavator", "wheel-loader", "bulldozer", "dump-truck", "crane-truck"});
        case "semi-trailer": return getRandomElement(new String[]{"flatbed-trailer", "curtainside-trailer", "tank-trailer", "car-carrier-trailer", "lowloader"});
        case "trailer": return getRandomElement(new String[]{"flatbed-trailer", "curtainside-trailer", "box-trailer"});
        case "farm-equipment": return getRandomElement(new String[]{"tractor", "combine-harvester", "forage-harvester", "sprayer", "plough"});
        default: return getRandomElement(BODY_TYPES);
    }
}

private boolean shouldIncludeHorsepower(String vehicleType) {

    return !vehicleType.equals("semi-trailer") && !vehicleType.equals("trailer");
}

private String createTitleForVehicleType(String vehicleType, String brand, String model, String horsepower, String configuration, String bodyType, String year) {
    StringBuilder title = new StringBuilder();
    title.append(brand.toUpperCase()).append(" ").append(model.toUpperCase());

    if (horsepower != null) {
        title.append(" ").append(horsepower);
    }

    title.append(" ").append(configuration);
    title.append(" ").append(bodyType.replace("-", " ").toUpperCase());
    title.append(" ").append(year);

    return title.toString();
}

private String createUrlSlug(String vehicleType, String brand, String model, String year, String configuration, long referenceNumber) {
    return String.format("%s-%s-%s-%s-%s-%s",
            vehicleType, brand, model, year, configuration, referenceNumber);
}

private String getRandomElement(String[] array) {
    return array[random.nextInt(array.length)];
}
}