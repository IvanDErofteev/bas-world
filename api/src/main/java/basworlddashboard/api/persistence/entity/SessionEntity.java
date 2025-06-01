package basworlddashboard.api.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SessionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   
    private Long session_id;

    @ManyToOne
    @JoinColumn(name = "browser_id")
    private BrowserEntity browser;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name = "os_id")
    private OperatingSystemEntity operating_system;

    @ManyToOne
    @JoinColumn(name = "device_id")
    private DeviceEntity device;

    @ManyToOne
    @JoinColumn(name = "engine_id")
    private EngineEntity engine;

    @OneToOne
    @JoinColumn(name = "geolocation_id")
    private GeolocationEntity geolocation;

    private String referer;
    private String utm_source;
    private String utm_medium;
    private String utm_campaign;
    private String utm_term;
    private String utm_content;
    private String google_click_id;
    private String bing_click_id;
    private String facebook_click_id;
    private String linkedin_click_id;
}
