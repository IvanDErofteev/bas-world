package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.Session;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class SessionGenerator {

    public List<Session> generateSession(long numberSessions, long numberUsers, long numberOSs, long numberBrowsers, long numberDevices, long numberEngines, long numberGeolocations) {
        List<Session> sessions = new ArrayList<>();
        for(int i = 0; i < numberSessions; i++){
            Session session = Session.builder()
                    .session_id((long) i+1)
                    .browser_id((long)(Math.random() * numberBrowsers + 1))
                    .user_id((long)(Math.random() * numberUsers + 1))
                    .os_id((long)(Math.random() * numberOSs + 1))
                    .device_id((long)(Math.random() * numberDevices + 1))
                    .engine_id((long)(Math.random() * numberEngines + 1))
                    .geolocation_id((long)(Math.random() * numberGeolocations + 1))
                    .referer(StringGenerator.generateString((int)(Math.random() * 50+10)))
                    .utm_source(StringGenerator.generateString((int)(Math.random() * 30+6)))
                    .utm_medium(StringGenerator.generateString((int)(Math.random() * 30+6)))
                    .utm_campaign(StringGenerator.generateString((int)(Math.random() * 30+6)))
                    .utm_term(StringGenerator.generateString((int)(Math.random() * 30+6)))
                    .utm_content(StringGenerator.generateString((int)(Math.random() * 30+6)))
                    .google_click_id(StringGenerator.generateString((int)(Math.random() * 100+1)))
                    .bing_click_id(StringGenerator.generateString((int)(Math.random() * 100+1)))
                    .facebook_click_id(StringGenerator.generateString((int)(Math.random() * 100+1)))
                    .linkedin_click_id(StringGenerator.generateString((int)(Math.random() * 100+1)))
                    .build();
            sessions.add(session);
        }
        return sessions;
    }
}
