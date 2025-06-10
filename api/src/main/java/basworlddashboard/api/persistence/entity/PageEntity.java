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
@Table(name = "pages")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   
    private Long page_id;
    private String title;
    private String url;
    private String canonical_url;
    private String design_size;
}
