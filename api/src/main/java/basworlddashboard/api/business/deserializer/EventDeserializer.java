package basworlddashboard.api.business.deserializer;

import basworlddashboard.api.eventgenerator.buisness.GeneratorService;
import basworlddashboard.api.model.*;
import basworlddashboard.api.persistence.*;
import basworlddashboard.api.persistence.entity.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EventDeserializer {

    private final OperatingSystemRepository operatingSystemRepository;
    GeneratorService generatorService;

    BrowserRepository browserRepository;
    DeviceRepository deviceRepository;
    EngineRepository engineRepository;
    EventRepository eventRepository;
    GeolocationRepository geolocationRepository;
    ItemRepository itemRepository;
    PageRepository pageRepository;
    SessionRepository sessionRepository;
    UserRepository userRepository;

    private static final int browserIndex = 0;
    private static final int deviceIndex = 1;
    private static final int engineIndex = 2;
    private static final int eventIndex = 3;
    private static final int geolocationIndex = 4;
    private static final int itemIndex = 5;
    private static final int osIndex = 6;
    private static final int pageIndex = 7;
    private static final int sessionIndex = 8;
    private static final int userIndex = 9;




    private static final String jsonFilePath = "Events.json";

    private final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());
    private List<List<Object>> eventData;
    EventData dtos;

    @PostConstruct
    public void init() {
        loadJson();
    }

    private void loadJson() {
        try {
            eventData = mapper.readValue(
                    new File(jsonFilePath),
                    new TypeReference<List<List<Object>>>() {}
            );
        } catch (IOException e) {
            System.err.println("Error loading JSON file: " + e.getMessage());
            // Makes it empty just IF it can't read it, but this shouldn't happen
            eventData = Collections.emptyList();
        }
    }

    public List<Browser> deserializeBrowsers() {
        if (eventData.isEmpty() || eventData.size() <= browserIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(browserIndex),
                new TypeReference<List<Browser>>() {}
        );
    }

    public List<Device> deserializeDevices() {
        if (eventData.isEmpty() || eventData.size() <= deviceIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(deviceIndex),
                new TypeReference<List<Device>>() {}
        );
    }

    public List<Engine> deserializeEngines() {
        if (eventData.isEmpty() || eventData.size() <= engineIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(engineIndex),
                new TypeReference<List<Engine>>() {}
        );
    }

    public List<Event> deserializeEvents() {
        if (eventData.isEmpty() || eventData.size() <= eventIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(eventIndex),
                new TypeReference<List<Event>>() {}
        );
    }

    public List<Geolocation> deserializeGeolocations() {
        if (eventData.isEmpty() || eventData.size() <= geolocationIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(geolocationIndex),
                new TypeReference<List<Geolocation>>() {}
        );
    }

    public List<Item> deserializeItems() {
        if (eventData.isEmpty() || eventData.size() <= itemIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(itemIndex),
                new TypeReference<List<Item>>() {}
        );
    }

    public List<OperatingSystem> deserializeOperatingSystems() {
        if (eventData.isEmpty() || eventData.size() <= osIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(osIndex),
                new TypeReference<List<OperatingSystem>>() {}
        );
    }

    public List<Page> deserializePages() {
        if (eventData.isEmpty() || eventData.size() <= pageIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(pageIndex),
                new TypeReference<List<Page>>() {}
        );
    }

    public List<Session> deserializeSessions() {
        if (eventData.isEmpty() || eventData.size() <= sessionIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(sessionIndex),
                new TypeReference<List<Session>>() {}
        );
    }

    public List<User> deserializeUsers() {
        if (eventData.isEmpty() || eventData.size() <= userIndex) {
            return Collections.emptyList();
        }
        return mapper.convertValue(
                eventData.get(userIndex),
                new TypeReference<List<User>>() {}
        );
    }

    public EventData deserializeAll() {
        return new EventData(
                deserializeBrowsers(),
                deserializeDevices(),
                deserializeEngines(),
                deserializeEvents(),
                deserializeGeolocations(),
                deserializeItems(),
                deserializeOperatingSystems(),
                deserializePages(),
                deserializeSessions(),
                deserializeUsers()
        );
    }

    public List<BrowserEntity> convertBrowserEntities() {
        return dtos.getBrowsers().stream()
                .map(dto -> BrowserEntity.builder()
                        .browser_id(dto.getBrowser_id())
                        .name(dto.getName())
                        .version(dto.getVersion())
                        .viewport_width(dto.getViewport_width())
                        .viewport_height(dto.getViewport_height())
                        .language(dto.getLanguage())
                        .cookies_enabled(dto.getCookies_enabled())
                        .javascript_enabled(dto.getJavascript_enabled())
                        .do_not_track_enabled(dto.getDo_not_track_enabled())
                        .build())
                .toList();
    }

    public List<DeviceEntity> convertDeviceEntities() {
        return dtos.getDevices().stream()
                .map(dto -> DeviceEntity.builder()
                        .device_id(dto.getDevice_id())
                        .type(dto.getType())
                        .vendor(dto.getVendor())
                        .model(dto.getModel())
                        .screen_width(dto.getScreen_width())
                        .screen_height(dto.getScreen_height())
                        .build())
                .toList();
    }

    public List<EngineEntity> convertEngineEntities() {
        return dtos.getEngines().stream()
                .map(dto -> EngineEntity.builder()
                        .engine_id(dto.getEngine_id())
                        .name(dto.getName())
                        .version(dto.getVersion())
                        .build())
                .toList();
    }

    public List<EventEntity> convertEventEntities(Map<Long, SessionEntity> sessionMap, Map<Long, PageEntity> pageMap) {
        return dtos.getEvents().stream()
                .map(dto -> EventEntity.builder()
                        .event_id(dto.getEvent_id())
                        .event_name(dto.getEvent_name())
                        .event_type(dto.getEvent_type())
                        .event_subtype(dto.getEvent_subtype())
                        .timestamp(dto.getTimestamp())
                        .session(sessionMap.get(dto.getSession_id()))
                        .page(pageMap.get(dto.getPage_id()))
                        .items(new ArrayList<>())
                        .build())
                .toList();
    }

    public List<GeolocationEntity> convertGeolocationEntities() {
        return dtos.getGeolocations().stream()
                .map(dto -> GeolocationEntity.builder()
                        .geolocation_id(dto.getGeolocation_id())
                        .latitude(dto.getLatitude())
                        .longitude(dto.getLongitude())
                        .country(dto.getCountry())
                        .region(dto.getRegion())
                        .city(dto.getCity())
                        .build())
                .toList();
    }

    public List<ItemEntity> convertItemEntities(Map<Long, EventEntity> eventMap) {
        return dtos.getItems().stream()
                .map(dto -> ItemEntity.builder()
                        .item_id(dto.getItem_id())
                        .name(dto.getName())
                        .brand(dto.getBrand())
                        .affiliation(dto.getAffiliation())
                        .category(dto.getCategory())
                        .category2(dto.getCategory2())
                        .variant(dto.getVariant())
                        .list_id(dto.getList_id())
                        .list_name(dto.getList_name())
                        .index(dto.getIndex())
                        .price(dto.getPrice())
                        .quantity(dto.getQuantity())
                        .event(eventMap.get(dto.getEvent_id()))
                        .build())
                .toList();
    }

    public List<OperatingSystemEntity> convertOperatingSystemEntities() {
        return dtos.getOperatingSystems().stream()
                .map(dto -> OperatingSystemEntity.builder()
                        .os_id(dto.getOs_id())
                        .name(dto.getName())
                        .version(dto.getVersion())
                        .build())
                .toList();
    }

    public List<PageEntity> convertPageEntities() {
        return dtos.getPages().stream()
                .map(dto -> PageEntity.builder()
                        .page_id(dto.getPage_id())
                        .title(dto.getTitle())
                        .url(dto.getUrl())
                        .canonical_url(dto.getCanonical_url())
                        .design_size(dto.getDesign_size())
                        .build())
                .toList();
    }

    public List<SessionEntity> convertSessionEntities(
            Map<Long, BrowserEntity> browserMap,
            Map<Long, UserEntity> userMap,
            Map<Long, OperatingSystemEntity> osMap,
            Map<Long, DeviceEntity> deviceMap,
            Map<Long, EngineEntity> engineMap,
            Map<Long, GeolocationEntity> geolocationMap
    ) {
        return dtos.getSessions().stream()
                .map(dto -> SessionEntity.builder()
                        .session_id(dto.getSession_id())
                        .browser(browserMap.get(dto.getBrowser_id()))
                        .user(userMap.get(dto.getUser_id()))
                        .operating_system(osMap.get(dto.getOs_id()))
                        .device(deviceMap.get(dto.getDevice_id()))
                        .engine(engineMap.get(dto.getEngine_id()))
                        .geolocation(geolocationMap.get(dto.getGeolocation_id()))
                        .referer(dto.getReferer())
                        .utm_source(dto.getUtm_source())
                        .utm_medium(dto.getUtm_medium())
                        .utm_campaign(dto.getUtm_campaign())
                        .utm_term(dto.getUtm_term())
                        .utm_content(dto.getUtm_content())
                        .google_click_id(dto.getGoogle_click_id())
                        .bing_click_id(dto.getBing_click_id())
                        .facebook_click_id(dto.getFacebook_click_id())
                        .linkedin_click_id(dto.getLinkedin_click_id())
                        .build())
                .toList();
    }

    public List<UserEntity> convertUserEntities() {
        return dtos.getUsers().stream()
                .map(dto -> UserEntity.builder()
                        .user_id(dto.getUser_id())
                        .user_email(dto.getUser_email())
                        .person_id(dto.getPerson_id())
                        .person_email(dto.getPerson_email())
                        .company_id(dto.getCompany_id())
                        .company_name(dto.getCompany_name())
                        .build())
                .toList();
    }

    public void saveJsonToDatabase(long EventNumbers) {
        generatorService.generate(EventNumbers);
        loadJson();
        dtos = deserializeAll();
        List<BrowserEntity> browserEntities = convertBrowserEntities();
        List<DeviceEntity> deviceEntities = convertDeviceEntities();
        List<EngineEntity> engineEntities = convertEngineEntities();
        List<GeolocationEntity> geolocationEntities = convertGeolocationEntities();
        List<OperatingSystemEntity> osEntities = convertOperatingSystemEntities();
        List<PageEntity> pageEntities = convertPageEntities();
        List<UserEntity> userEntities = convertUserEntities();

        Map<Long, BrowserEntity> browserMap = browserEntities.stream()
                .collect(Collectors.toMap(BrowserEntity::getBrowser_id, b -> b));

        Map<Long, DeviceEntity> deviceMap = deviceEntities.stream()
                .collect(Collectors.toMap(DeviceEntity::getDevice_id, d -> d));

        Map<Long, EngineEntity> engineMap = engineEntities.stream()
                .collect(Collectors.toMap(EngineEntity::getEngine_id, e -> e));

        Map<Long, GeolocationEntity> geolocationMap = geolocationEntities.stream()
                .collect(Collectors.toMap(GeolocationEntity::getGeolocation_id, g -> g));

        Map<Long, OperatingSystemEntity> osMap = osEntities.stream()
                .collect(Collectors.toMap(OperatingSystemEntity::getOs_id, os -> os));

        Map<Long, PageEntity> pageMap = pageEntities.stream()
                .collect(Collectors.toMap(PageEntity::getPage_id, p -> p));

        Map<Long, UserEntity> userMap = userEntities.stream()
                .collect(Collectors.toMap(UserEntity::getUser_id, u -> u));

        List<SessionEntity> sessionEntities = convertSessionEntities(
                browserMap,
                userMap,
                osMap,
                deviceMap,
                engineMap,
                geolocationMap
        );

        Map<Long, SessionEntity> sessionMap = sessionEntities.stream()
                .collect(Collectors.toMap(SessionEntity::getSession_id, s -> s));

        List<EventEntity> eventEntities = convertEventEntities(sessionMap, pageMap);

        Map<Long, EventEntity> eventMap = eventEntities.stream()
                .collect(Collectors.toMap(EventEntity::getEvent_id, e -> e));

        List<ItemEntity> itemEntities = convertItemEntities(eventMap);

        browserRepository.saveAll(browserEntities);
        userRepository.saveAll(userEntities);
        deviceRepository.saveAll(deviceEntities);
        engineRepository.saveAll(engineEntities);
        geolocationRepository.saveAll(geolocationEntities);
        pageRepository.saveAll(pageEntities);
        operatingSystemRepository.saveAll(osEntities);
        sessionRepository.saveAll(sessionEntities);
        eventRepository.saveAll(eventEntities);
        itemRepository.saveAll(itemEntities);

    }
}
