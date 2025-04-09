package basworlddashboard.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "browser")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Browser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long browser_id;
    private Long session_id;
    private String name;
    private String version;
    private Long viewport_width;
    private Long viewport_height;
    private String language;
    private Boolean cookies_enabled;
    private Boolean javascript_enabled;
    private Boolean do_not_track_enabled;
}
