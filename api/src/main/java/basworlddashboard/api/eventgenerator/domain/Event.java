package basworlddashboard.api.eventgenerator.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Event {
    private Long event_id;
    private Long session_id;
    private Long user_id;
    private Long page_id;
    private String event_name;
    private String event_type;
    private String event_subtype;
    private LocalDateTime timestamp;
}
