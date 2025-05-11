package basworlddashboard.api.eventgenerator.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Session {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long session_id;
    private Long browser_id;
    private Long user_id;
    private Long device_id;
    private Long engine_id;
    private Long geolocation_id;
    private Long os_id;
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
