package basworlddashboard.api.persistence;

import basworlddashboard.api.model.User;
import basworlddashboard.api.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

}