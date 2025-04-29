package basworlddashboard.api.business.impl;


import basworlddashboard.api.business.UserService;
import basworlddashboard.api.model.User;
import basworlddashboard.api.persistence.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl {
    UserRepository userRepository;
//
//    @Override
//    public List<User> getAllUsers() {
//        return userRepository.findAll();
//    }
//
//    @Override
//    public Optional<User> getUserById(Long id) {
//        return userRepository.findById(id);
//    }
//
//    @Override
//    public User createUser(User user) {
//        return userRepository.save(user);
//    }
//
//    @Override
//    public User updateUser(User updatedUser) {
//        return userRepository.findById(updatedUser.getUser_id())
//                .map(user -> {
//                    user.setUser_email(updatedUser.getUser_email());
//                    user.setPerson_id(updatedUser.getPerson_id());
//                    user.setPerson_email(updatedUser.getPerson_email());
//                    user.setCompany_id(updatedUser.getCompany_id());
//                    user.setCompany_name(updatedUser.getCompany_name());
//                    return userRepository.save(user);
//                })
//                .orElseThrow(() -> new RuntimeException("User not found with id: " + updatedUser.getUser_id()));
//    }
//
//    @Override
//    public void deleteUser(Long id) {
//        userRepository.deleteById(id);
//    }

}
