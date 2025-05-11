package basworlddashboard.api.eventgenerator.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Long user_id;
    private String user_email;
    private Long person_id;
    private String person_email;
    private Long company_id;
    private String company_name;

}
