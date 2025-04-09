package basworlddashboard.api.persistence;

import basworlddashboard.api.model.Item;
import basworlddashboard.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
