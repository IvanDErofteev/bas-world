package basworlddashboard.api.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "browsers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BrowserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long browser_id;
    private String name;
    private String version;
    private Long viewport_width;
    private Long viewport_height;
    private String language;
    private Boolean cookies_enabled;
    private Boolean javascript_enabled;
    private Boolean do_not_track_enabled;
}
