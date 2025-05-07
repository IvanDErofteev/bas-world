package basworlddashboard.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pages")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Page {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long page_id;
    private String title;
    private String url;
    private String canonical_url;
    private String design_size;
}
