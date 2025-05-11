package basworlddashboard.api.persistence.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.mapping.Join;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "events")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventEntity {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long event_id;

    @ManyToOne
    @JoinColumn(name = "session_id")
    private SessionEntity session;

    @OneToOne
    @JoinColumn(name = "page_id")
    private PageEntity page;

    @OneToMany(mappedBy = "event", fetch = FetchType.EAGER)
    private List<ItemEntity> items;

    private String event_name;
    private String event_type;
    private String event_subtype;
    private LocalDateTime timestamp;
}
