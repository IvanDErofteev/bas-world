package basworlddashboard.api.eventgenerator.buisness;

import basworlddashboard.api.eventgenerator.domain.Event;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class EventGenerator {

    private static final List<String> EVENT_TYPES = List.of("page_visit", "view_item_list", "select_item", "sort", "element_interaction");
    private final Random random = new Random();

    public List<Event> generateEvent(long numberEvents, long numberSessions, long numberUsers, long numberPages) {
        List<Event> events = new ArrayList<>();
        for (int i = 0; i < numberEvents; i++) {
            Event event = Event.builder()
                    .session_id((long) (Math.random() * numberSessions + 1))
                    .user_id((long) (Math.random() * numberUsers + 1))
                    .page_id((long) (Math.random() * numberPages + 1))
                    .event_name(StringGenerator.generateString((int) (Math.random() * 22 + 4)))
                    .event_type(getRandomEventType())
                    .event_subtype(StringGenerator.generateString((int) (Math.random() * 22 + 4)))
                    .timestamp(generateTimestamp())
                    .build();
            events.add(event);
        }
        return events;
    }
    private String getRandomEventType() {
        double r = random.nextDouble(); // value between 0.0 and 1.0
        
        if (r < 0.4) {  // 40% chance
            return "page_visit";
        } else if (r < 0.7) {  // 30% chance
            return "view_item_list";
        } else if (r < 0.85) {  // 15% chance
            return "select_item";
        } else if (r < 0.95) {  // 10% chance
            return "sort";
        } else {  // 5% chance
            return "element_interaction";
        }
    }

    public LocalDateTime generateTimestamp() {
            long monthNum = (long)(Math.random()*12+1);

            //long year = (long)(Math.random()*6);
            long year = 5; //only for now as we have only 20 events

            long dayNum;

            if(monthNum == 2 && (year == 0 || year == 4)) {
                dayNum = (long)(Math.random()*29+1);
            }
            else if (monthNum == 2){
                dayNum = (long)(Math.random()*28+1);
            }
            else if (monthNum == 1 || monthNum == 3 || monthNum == 5 || monthNum == 7 || monthNum == 8 || monthNum == 10 || monthNum == 12) {
                dayNum = (long)(Math.random()*31+1);
            }
            else {
                dayNum = (long)(Math.random()*30+1);
            }

            String day;
            if (dayNum < 10) {
                day = "0" + dayNum;
            }
            else {
                day = "" + dayNum;
            }

            String month;
            if (monthNum < 10) {
                month = "0" + monthNum;
            }
            else {
                month = "" + monthNum;
            }

            String hour = ""+(long)(Math.random()*24);
            if (hour.length() == 1) {
                hour = "0" + hour;
            }
            String minute = ""+(long)(Math.random()*60);
            if (minute.length() == 1) {
                minute = "0" + minute;
            }
            String second = ""+(long)(Math.random()*60);
            if (second.length() == 1) {
                second = "0" + second;
            }

        return LocalDateTime.parse("202"+year+"-"+month+"-"+day+"T"+hour+":"+minute+":"+second);
    }
}
