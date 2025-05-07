package basworlddashboard.api.eventgenerator.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Page {
    private Long page_id;
    private String title;
    private String url;
    private String canonical_url;
    private String design_size;

}
