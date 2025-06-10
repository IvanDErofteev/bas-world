package basworlddashboard.api.config;

import basworlddashboard.api.persistence.BrowserRepository;
import basworlddashboard.api.persistence.DeviceRepository;
import basworlddashboard.api.persistence.EngineRepository;
import basworlddashboard.api.persistence.ItemRepository;
import basworlddashboard.api.persistence.OperatingSystemRepository;
import basworlddashboard.api.persistence.PageRepository;
import basworlddashboard.api.persistence.UserRepository;
import basworlddashboard.api.persistence.entity.*;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DatabaseInitializer {

    private final BrowserRepository browserRepository;
    private final DeviceRepository deviceRepository;
    private final EngineRepository engineRepository;
    private final ItemRepository itemRepository;
    private final OperatingSystemRepository operatingSystemRepository;
    private final PageRepository pageRepository;
    private final UserRepository userRepository;

    @PostConstruct
    public void initialize() {
        if (browserRepository.count() == 0) {
            initializeBrowsers();
        }
        if (deviceRepository.count() == 0) {
            initializeDevices();
        }
        if (engineRepository.count() == 0) {
            initializeEngines();
        }
        if (operatingSystemRepository.count() == 0) {
            initializeOperatingSystems();
        }
        if (pageRepository.count() == 0) {
            initializePages();
        }
        if (userRepository.count() == 0) {
            initializeUsers();
        }
        if (itemRepository.count() == 0) {
            initializeItems();
        }
    }

    private void initializeBrowsers() {
        List<String> languages = Arrays.asList("Arabic", "Bulgarian", "Danish", "German", "English", "Spanish", 
            "Finnish", "French", "Croatian", "Italian", "Dutch", "Norwegian", "Polish", "Portuguese", 
            "Romanian", "Russian", "Swedish");
        List<String> browserNames = Arrays.asList("Chrome", "Microsoft Edge", "Firefox", "Opera", "Safari", "Internet Explorer");
        
        List<BrowserEntity> browsers = new ArrayList<>();
        for (String name : browserNames) {
            for (String language : languages) {
                BrowserEntity browser = BrowserEntity.builder()
                    .name(name)
                    .version("v" + (int)(Math.random() * 10) + "." + (int)(Math.random() * 10))
                    .viewport_width((long)(Math.random() * 1120 + 801))
                    .viewport_height((long)(Math.random() * 480 + 601))
                    .language(language)
                    .cookies_enabled(true)
                    .javascript_enabled(true)
                    .do_not_track_enabled(false)
                    .build();
                browsers.add(browser);
            }
        }
        browserRepository.saveAll(browsers);
    }

    private void initializeDevices() {
        List<String> deviceTypes = Arrays.asList("Computer", "Phone", "Tablet");
        List<String> computerModels = Arrays.asList("MacBook Pro", "Dell XPS", "Lenovo ThinkPad", "HP EliteBook", "ASUS ROG");
        List<String> phoneModels = Arrays.asList("iPhone 14", "Samsung Galaxy S23", "Google Pixel 7", "OnePlus 11", "Xiaomi 13");
        List<String> tabletModels = Arrays.asList("iPad Pro", "Samsung Galaxy Tab", "Microsoft Surface Pro", "Lenovo Yoga Tab", "Amazon Fire HD");
        
        List<DeviceEntity> devices = new ArrayList<>();
        
        // Add computers
        for (String model : computerModels) {
            DeviceEntity device = DeviceEntity.builder()
                .type("Computer")
                .vendor(model.split(" ")[0])
                .model(model)
                .screen_width((long)(Math.random() * 1120 + 801))
                .screen_height((long)(Math.random() * 480 + 601))
                .build();
            devices.add(device);
        }
        
        // Add phones
        for (String model : phoneModels) {
            DeviceEntity device = DeviceEntity.builder()
                .type("Phone")
                .vendor(model.split(" ")[0])
                .model(model)
                .screen_width((long)(Math.random() * 500 + 300))
                .screen_height((long)(Math.random() * 800 + 600))
                .build();
            devices.add(device);
        }
        
        // Add tablets
        for (String model : tabletModels) {
            DeviceEntity device = DeviceEntity.builder()
                .type("Tablet")
                .vendor(model.split(" ")[0])
                .model(model)
                .screen_width((long)(Math.random() * 800 + 600))
                .screen_height((long)(Math.random() * 1000 + 800))
                .build();
            devices.add(device);
        }
        
        deviceRepository.saveAll(devices);
    }

    private void initializeEngines() {
        List<String> engineNames = Arrays.asList("WebKit", "Blink", "Gecko", "Presto", "Trident");
        List<EngineEntity> engines = new ArrayList<>();
        
        for (String name : engineNames) {
            EngineEntity engine = EngineEntity.builder()
                .name(name)
                .version("v" + (int)(Math.random() * 10) + "." + (int)(Math.random() * 10))
                .build();
            engines.add(engine);
        }
        
        engineRepository.saveAll(engines);
    }

    private void initializeOperatingSystems() {
        List<String> osNames = Arrays.asList("Windows", "Mac", "Linux", "Unix", "Solaris");
        List<OperatingSystemEntity> operatingSystems = new ArrayList<>();
        
        for (String name : osNames) {
            OperatingSystemEntity os = OperatingSystemEntity.builder()
                .name(name)
                .version("v" + (int)(Math.random() * 10) + "." + (int)(Math.random() * 10))
                .build();
            operatingSystems.add(os);
        }
        
        operatingSystemRepository.saveAll(operatingSystems);
    }

    private void initializePages() {
        String[] vehicleTypes = {
            "tractorhead", "truck", "light-commercial-vehicle", "construction-equipment",
            "semi-trailer", "trailer", "farm-equipment"
        };
        
        String[] tractorheadBrands = {
            "daf", "mercedes", "man", "volvo", "scania", "renault", "iveco"
        };
        
        String[] truckBrands = {
            "daf", "mercedes", "man", "volvo", "scania", "renault", "iveco", "ford", "isuzu"
        };
        
        String[] years = {"2018", "2019", "2020", "2021", "2022", "2023", "2024", "2025"};
        String[] configurations = {"4x2", "4x4", "6x2", "6x4", "8x2", "8x4", "8x6"};
        
        List<PageEntity> pages = new ArrayList<>();
        
        // Generate pages for each vehicle type and brand combination
        for (String vehicleType : vehicleTypes) {
            String[] brands = getBrandsForVehicleType(vehicleType, tractorheadBrands, truckBrands);
            for (String brand : brands) {
                for (String year : years) {
                    for (String config : configurations) {
                        String title = String.format("%s %s %s %s", brand.toUpperCase(), vehicleType.toUpperCase(), config, year);
                        String urlSlug = String.format("%s-%s-%s-%s", vehicleType, brand, year, config);
                        String url = "https://www.basworld.com/vehicles/used/" + urlSlug;
                        
                        PageEntity page = PageEntity.builder()
                            .title(title)
                            .url(url)
                            .canonical_url(url)
                            .design_size("1920x1080")
                            .build();
                        pages.add(page);
                    }
                }
            }
        }
        
        pageRepository.saveAll(pages);
    }

    private String[] getBrandsForVehicleType(String vehicleType, String[] tractorheadBrands, String[] truckBrands) {
        switch (vehicleType) {
            case "tractorhead":
                return tractorheadBrands;
            case "truck":
                return truckBrands;
            default:
                return truckBrands;
        }
    }

    private void initializeUsers() {
        List<String> companies = Arrays.asList(
            "BAS World", "Global Transport", "Heavy Equipment Co", "Agricultural Solutions",
            "Construction Masters", "Logistics Pro", "Fleet Management Inc"
        );
        
        List<UserEntity> users = new ArrayList<>();
        
        for (int i = 0; i < 50; i++) {
            String company = companies.get((int)(Math.random() * companies.size()));
            String userEmail = String.format("user%d@%s.com", i + 1, company.toLowerCase().replace(" ", ""));
            String personEmail = String.format("person%d@%s.com", i + 1, company.toLowerCase().replace(" ", ""));
            
            UserEntity user = UserEntity.builder()
                .user_email(userEmail)
                .person_id((long)(i + 1))
                .person_email(personEmail)
                .company_id((long)(companies.indexOf(company) + 1))
                .company_name(company)
                .build();
            users.add(user);
        }
        
        userRepository.saveAll(users);
    }

    private void initializeItems() {
        List<String> categories = Arrays.asList("Tractor", "Truck", "Machinery");
        List<String> brands = Arrays.asList(
            "Volvo", "Scania", "MAN", "Mercedes-Benz", "DAF", "Iveco", "Renault",
            "Kenworth", "Peterbilt", "Freightliner", "Mack", "Western Star",
            "International", "Hino", "Isuzu", "Foton", "Tata", "Kamaz", "Ford", "Hyundai"
        );
        
        List<ItemEntity> items = new ArrayList<>();
        List<PageEntity> pages = pageRepository.findAll();
        
        for (String category : categories) {
            for (String brand : brands) {
                for (int i = 0; i < 5; i++) {
                    // Get a random page title for the item name
                    PageEntity randomPage = pages.get((int)(Math.random() * pages.size()));
                    
                    ItemEntity item = ItemEntity.builder()
                        .name(randomPage.getTitle())
                        .brand(brand)
                        .affiliation("BAS World")
                        .category("Commercial Vehicles")
                        .category2(category)
                        .variant(String.format("Model %d", i + 1))
                        .list_id(String.format("LIST-%d", i + 1))
                        .list_name(String.format("%s %s List", brand, category))
                        .index((long)(i + 1))
                        .price((double)Math.round((Math.random() * 605 + 251) * 100) / 100)
                        .quantity((long)(Math.random() * 15 + 1))
                        .build();
                    items.add(item);
                }
            }
        }
        
        itemRepository.saveAll(items);
    }
} 