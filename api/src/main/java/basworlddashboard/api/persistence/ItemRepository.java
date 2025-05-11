package basworlddashboard.api.persistence;

import basworlddashboard.api.model.Item;
import basworlddashboard.api.model.User;
import basworlddashboard.api.persistence.entity.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<ItemEntity, Long> {
}
