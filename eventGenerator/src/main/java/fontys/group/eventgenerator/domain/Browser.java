package fontys.group.eventgenerator.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Browser {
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
