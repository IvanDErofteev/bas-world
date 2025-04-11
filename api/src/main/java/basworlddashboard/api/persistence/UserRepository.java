package basworlddashboard.api.persistence;

import basworlddashboard.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}