package fontys.group.eventgenerator.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Session {
    private Long session_id;
    private Long user_id;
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
