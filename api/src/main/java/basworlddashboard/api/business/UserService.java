package basworlddashboard.api.business;

import basworlddashboard.api.model.User;

import java.util.List;
import java.util.Optional;


public interface UserService {
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    User createUser(User user);
    User updateUser(User updatedUser);
    void deleteUser(Long id);
}
