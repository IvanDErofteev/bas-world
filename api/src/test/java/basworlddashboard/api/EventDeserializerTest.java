package basworlddashboard.api;

import basworlddashboard.api.business.deserializer.EventData;
import basworlddashboard.api.business.deserializer.EventDeserializer;
import basworlddashboard.api.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EventDeserializerTest {

    //Don't ask why browsers and devices are separate instead of just deserialize all,
    //I got bored after making the first 3 and was like "yeah I'll just do the deserializeall now" sry :)
    @Autowired
    private EventDeserializer deserializer;

//    @BeforeEach
//    void setUp() {
//        deserializer = new EventDeserializer();
//    }

//    @Test
//    void testDeserializeBrowsers() {
//        List<Browser> browsers = deserializer.deserializeBrowsers();
//
//        // Verify that browsers were loaded
//        assertNotNull(browsers);
//        assertFalse(browsers.isEmpty());
//
//        // Test the first browser's properties
//        Browser firstBrowser = browsers.get(0);
//        assertEquals(1, firstBrowser.getBrowser_id());
//        assertEquals(1, firstBrowser.getSession_id());
//        assertNotNull(firstBrowser.getName());
//        assertNotNull(firstBrowser.getVersion());
//    }
//    @Test
//    void testDeserializeItems() {
//        List<Item> items = deserializer.deserializeItems();
//
//        // Verify that browsers were loaded
//        assertNotNull(items);
//        assertFalse(items.isEmpty());
//
//        // Test the first browser's properties
//        Item firstItem = items.get(0);
//        assertEquals(1, firstItem.getItem_id());
//    }
//
//    @Test
//    void testDeserializeDevices() {
//        List<Device> devices = deserializer.deserializeDevices();
//
//        assertNotNull(devices);
//        assertFalse(devices.isEmpty());
//
//        Device firstDevice = devices.get(0);
//        assertEquals(1, firstDevice.getDevice_id());
//        assertEquals(1, firstDevice.getSession_id());
//        assertNotNull(firstDevice.getType());
//    }
//
//    @Test
//    void testDeserializeEvents() {
//        List<Event> events = deserializer.deserializeEvents();
//
//        assertNotNull(events);
//        assertFalse(events.isEmpty());
//
//        Event firstEvent = events.get(0);
//        assertEquals(1, firstEvent.getEvent_id());
//        assertEquals(1, firstEvent.getSession_id());
//        assertEquals(1, firstEvent.getUser_id());
//        assertEquals(1, firstEvent.getPage_id());
//        assertNotNull(firstEvent.getEvent_name());
//    }
//
//    @Test
//    void testDeserializeAll() {
//        EventData allData = deserializer.deserializeAll();
//
//        assertNotNull(allData);
//
//        // Checks all of za things
//        assertNotNull(allData.getBrowsers());
//        assertNotNull(allData.getDevices());
//        assertNotNull(allData.getEngines());
//        assertNotNull(allData.getEvents());
//        assertNotNull(allData.getGeolocations());
//        assertNotNull(allData.getItems());
//        assertNotNull(allData.getOperatingSystems());
//        assertNotNull(allData.getPages());
//        assertNotNull(allData.getSessions());
//        assertNotNull(allData.getUsers());
//
//        // Makes sure nothing is empty
//        assertFalse(allData.getBrowsers().isEmpty());
//        assertFalse(allData.getDevices().isEmpty());
//        assertFalse(allData.getEngines().isEmpty());
//        assertFalse(allData.getEvents().isEmpty());
//        assertFalse(allData.getGeolocations().isEmpty());
//        assertFalse(allData.getItems().isEmpty());
//        assertFalse(allData.getOperatingSystems().isEmpty());
//        assertFalse(allData.getPages().isEmpty());
//        assertFalse(allData.getSessions().isEmpty());
//        assertFalse(allData.getUsers().isEmpty());
//    }
//
//    @Test
//    void testRelationships() {
//        EventData allData = deserializer.deserializeAll();
//
//        // Get the first user
//        User firstUser = allData.getUsers().get(0);
//        assertNotNull(firstUser);
//
//        // Verify sessions for this user exist
//        List<Session> userSessions = allData.getSessions().stream()
//                .filter(session -> session.getUser_id() == firstUser.getUser_id())
//                .toList();
//
//        assertFalse(userSessions.isEmpty());
//
//        // Verify events linked to the user's session exist
//        Session firstSession = userSessions.get(0);
//
//        List<Event> sessionEvents = allData.getEvents().stream()
//                .filter(event -> event.getSession_id() == firstSession.getSession_id())
//                .toList();
//
//        assertFalse(sessionEvents.isEmpty());
//    }
}