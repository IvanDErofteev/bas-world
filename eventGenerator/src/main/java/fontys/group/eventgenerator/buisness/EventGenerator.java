package fontys.group.eventgenerator.buisness;

import fontys.group.eventgenerator.domain.Event;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EventGenerator {

    public List<Event> generateEvent(long numberEvents, long numberSessions, long numberUsers, long numberPages) {
        List<Event> events = new ArrayList<>();
        List<String> eventTypes = Arrays.asList("BuyRequest","ProductView","ProductView","ProductView","ProductView","ProductView","ProductView","ProductView","PageView","PageView","PageView","PageView","PageView","ButtonClick","ButtonClick","ButtonClick","ButtonClick","ButtonClick","ButtonClick","LoginAttempt", "LoginSuccess","FilterApplied", "SortChanged");
        for(int i = 0; i < numberEvents; i++) {
            Event  event = Event.builder()
                    .event_id((long) i+1)
                    .session_id((long)(Math.random() * numberSessions + 1))
                    .user_id((long)(Math.random() * numberUsers + 1))
                    .page_id((long)(Math.random() * numberPages + 1))
                    .event_name(StringGenerator.generateString((int)(Math.random() * 22+4)))
                    .event_type(eventTypes.get((int)(Math.random() * eventTypes.size())))
                    .event_subtype(StringGenerator.generateString((int)(Math.random() * 22+4)))
                    .timestamp(generateTimestamp())
                    .build();
            events.add(event);


        }
        return events;
    }

    public LocalDateTime generateTimestamp() {
            long monthNum = (long)(Math.random()*12+1);

            long dayNum;

            if (monthNum == 2){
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

        return LocalDateTime.parse("2025-"+month+"-"+day+"T"+hour+":"+minute+":"+second);
    }
}
