package basworlddashboard.api.model;

import eventgenerator.domain.Browser;
import eventgenerator.domain.Device;
import eventgenerator.domain.Engine;
import eventgenerator.domain.Event;
import eventgenerator.domain.Geolocation;
import eventgenerator.domain.Item;
import eventgenerator.domain.OperatingSystem;
import eventgenerator.domain.Page;
import eventgenerator.domain.Session;
import eventgenerator.domain.User;
import lombok.Data;

import java.util.List;

@Data
public class EventDataWrapper {
    private List<Browser> browsers;
    private List<Device> devices;
    private List<Engine> engines;
    private List<Event> events;
    private List<Geolocation> geolocations;
    private List<Item> items;
    private List<OperatingSystem> os;
    private List<Page> pages;
    private List<Session> sessions;
    private List<User> users;
}
