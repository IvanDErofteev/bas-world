package basworlddashboard.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long event_id;
    private Long session_id;
    private Long user_id;
    private Long page_id;
    private String event_name;
    private String event_type;
    private String event_subtype;
    private LocalDateTime timestamp;
}
