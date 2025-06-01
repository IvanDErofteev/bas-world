package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.persistence.*;
import basworlddashboard.api.persistence.entity.*;
import basworlddashboard.api.websocket.EventWebSocketController;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventGeneratorService {
    private final BrowserRepository browserRepository;
    private final DeviceRepository deviceRepository;
    private final EngineRepository engineRepository;
    private final ItemRepository itemRepository;
    private final OperatingSystemRepository operatingSystemRepository;
    private final PageRepository pageRepository;
    private final UserRepository userRepository;
    private final SessionRepository sessionRepository;
    private final EventRepository eventRepository;
    private final GeolocationGenerator geolocationGenerator;
    private final EventWebSocketController eventWebSocketController;

    private ScheduledExecutorService scheduler;
    private ScheduledFuture<?> scheduledTask;

    private static final List<String> EVENT_TYPES = Arrays.asList(
        "page_visit", "view_item_list", "select_item", "sort", "element_interaction"
    );

    private static final Map<String, Double> EVENT_TYPE_WEIGHTS = Map.of(
        "page_visit", 0.4,
        "view_item_list", 0.25,
        "select_item", 0.15,
        "sort", 0.1,
        "element_interaction", 0.1
    );

    public void startContinuousGeneration() {
        if (scheduler == null) {
            scheduler = Executors.newSingleThreadScheduledExecutor();
        }
        
        if (scheduledTask == null || scheduledTask.isDone()) {
            scheduledTask = scheduler.scheduleAtFixedRate(
                this::generateContinuousEvents,
                0,  // Start immediately
                4,  // Run every 2 seconds
                TimeUnit.SECONDS
            );
        }
    }

    public void stopContinuousGeneration() {
        if (scheduledTask != null && !scheduledTask.isDone()) {
            scheduledTask.cancel(false);
        }
    }

    private void generateContinuousEvents() {
        try {
            // Generate 2-3 random events
            int numberOfEvents = (int) (Math.random() * 2) + 3; // Random number between 2 and 3
            generateEvents(numberOfEvents);
            // Broadcast the updated events after each generation
            eventWebSocketController.broadcastAllEvents();
        } catch (Exception e) {
            System.err.println("Error in continuous event generation: " + e.getMessage());
        }
    }

    public void generateEvents(long numberOfEvents) {
        List<BrowserEntity> browsers = browserRepository.findAll();
        List<DeviceEntity> devices = deviceRepository.findAll();
        List<EngineEntity> engines = engineRepository.findAll();
        List<OperatingSystemEntity> operatingSystems = operatingSystemRepository.findAll();
        List<PageEntity> pages = pageRepository.findAll();
        List<UserEntity> users = userRepository.findAll();
        List<ItemEntity> items = itemRepository.findAll();

        if (browsers.isEmpty() || devices.isEmpty() || engines.isEmpty() || 
            operatingSystems.isEmpty() || pages.isEmpty() || users.isEmpty() || items.isEmpty()) {
            throw new IllegalStateException("Required data not found in database");
        }

        // Set start date to January 1st, 2023
        LocalDateTime startDate = LocalDateTime.of(2023, 1, 1, 0, 0);
        LocalDateTime endDate = LocalDateTime.now();
        
        // Calculate total minutes between start and end date
        long totalMinutes = ChronoUnit.MINUTES.between(startDate, endDate);
        
        List<EventEntity> events = new ArrayList<>();

        for (int i = 0; i < numberOfEvents; i++) {
            UserEntity user = getRandomElement(users);
            String eventType = getRandomEventType();
            
            // Generate random timestamp between start and end date
            long randomMinutes = (long) (Math.random() * totalMinutes);
            LocalDateTime eventTime = startDate.plusMinutes(randomMinutes);

            // Generate page visit event first if needed
            if (!eventType.equals("page_visit")) {
                EventEntity pageVisitEvent = createEvent(
                    user, "page_visit", eventTime.minusMinutes(5),
                    browsers, devices, engines, operatingSystems, pages, items
                );
                events.add(pageVisitEvent);

                // Generate view_item_list event if needed
                if (Arrays.asList("select_item", "sort", "element_interaction").contains(eventType)) {
                    EventEntity viewListEvent = createEvent(
                        user, "view_item_list", eventTime.minusMinutes(2),
                        browsers, devices, engines, operatingSystems, pages, items
                    );
                    events.add(viewListEvent);
                }
            }

            // Generate the main event
            EventEntity mainEvent = createEvent(
                user, eventType, eventTime,
                browsers, devices, engines, operatingSystems, pages, items
            );
            events.add(mainEvent);
        }

        eventRepository.saveAll(events);
    }

    public void deleteAllEvents() {
        sessionRepository.deleteAll();
    }

    private EventEntity createEvent(
        UserEntity user,
        String eventType,
        LocalDateTime timestamp,
        List<BrowserEntity> browsers,
        List<DeviceEntity> devices,
        List<EngineEntity> engines,
        List<OperatingSystemEntity> operatingSystems,
        List<PageEntity> pages,
        List<ItemEntity> items
    ) {
        // Create session
        SessionEntity session = SessionEntity.builder()
            .browser(getRandomElement(browsers))
            .user(user)
            .operating_system(getRandomElement(operatingSystems))
            .device(getRandomElement(devices))
            .engine(getRandomElement(engines))
            .geolocation(geolocationGenerator.generate())
            .build();
        session = sessionRepository.save(session);

        // Create event
        EventEntity event = EventEntity.builder()
            .session(session)
            .page(getRandomElement(pages))
            .event_name(eventType)
            .event_type(eventType)
            .event_subtype(getEventSubtype(eventType))
            .timestamp(timestamp)
            .items(new ArrayList<>())
            .build();

        // Add items based on event type
        if (!eventType.equals("page_visit")) {
            List<ItemEntity> eventItems = getItemsForEventType(eventType, items);
            event.setItems(eventItems);
        }

        return event;
    }

    private String getRandomEventType() {
        double random = Math.random();
        double cumulativeWeight = 0.0;
        
        for (Map.Entry<String, Double> entry : EVENT_TYPE_WEIGHTS.entrySet()) {
            cumulativeWeight += entry.getValue();
            if (random <= cumulativeWeight) {
                return entry.getKey();
            }
        }
        
        return "page_visit"; // Default fallback
    }

    private String getEventSubtype(String eventType) {
        switch (eventType) {
            case "page_visit":
                return "page_load";
            case "view_item_list":
                return "list_view";
            case "select_item":
                return "item_click";
            case "sort":
                return "list_sort";
            case "element_interaction":
                return "button_click";
            default:
                return "unknown";
        }
    }

    private List<ItemEntity> getItemsForEventType(String eventType, List<ItemEntity> allItems) {
        switch (eventType) {
            case "view_item_list":
            case "sort":
                // Return 3-7 random items
                int listSize = (int) (Math.random() * 5) + 3;
                return getRandomElements(allItems, listSize);
            case "select_item":
            case "element_interaction":
                // Return 1 random item
                return Collections.singletonList(getRandomElement(allItems));
            default:
                return new ArrayList<>();
        }
    }

    private <T> T getRandomElement(List<T> list) {
        return list.get((int) (Math.random() * list.size()));
    }

    private <T> List<T> getRandomElements(List<T> list, int count) {
        List<T> shuffled = new ArrayList<>(list);
        Collections.shuffle(shuffled);
        return shuffled.stream()
            .limit(Math.min(count, list.size()))
            .collect(Collectors.toList());
    }
} 