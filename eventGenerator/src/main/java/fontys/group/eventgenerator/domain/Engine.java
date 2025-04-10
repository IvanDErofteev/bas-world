package fontys.group.eventgenerator.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Engine {
    private Long engine_id;
    private Long session_id;
    private String name;
    private String version;
}
