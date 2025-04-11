package basworlddashboard.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "operating_systems")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OperatingSystem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long os_id;
    private Long session_id;
    private String name;
    private String version;
}
