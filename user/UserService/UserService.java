package com.playgalaxy.user.UserService;

import com.playgalaxy.user.UserModel.User;
import com.playgalaxy.user.UserRepository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 1. Register User
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    // 2. Get All Users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 3. Get User By ID
    public User getUserById(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    // 4. Update User
    public User updateUser(String id, User updatedUser) {
        User existingUser = getUserById(id);
        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setPassword(updatedUser.getPassword());
        existingUser.setRole(updatedUser.getRole());
        existingUser.setTwoFactorEnabled(updatedUser.getTwoFactorEnabled());
        existingUser.setParentalControl(updatedUser.getParentalControl());
        return userRepository.save(existingUser);
    }
    
    // 5.Patch User
 // Partial Update User (PATCH)
    public User patchUser(String id, User updates) {
        User existingUser = getUserById(id);

        if (updates.getName() != null) {
            existingUser.setName(updates.getName());
        }
        if (updates.getEmail() != null) {
            existingUser.setEmail(updates.getEmail());
        }
        if (updates.getPassword() != null) {
            existingUser.setPassword(updates.getPassword());
        }
        if (updates.getRole() != null) {
            existingUser.setRole(updates.getRole());
        }
        if (updates.getTwoFactorEnabled() != null) {
            existingUser.setTwoFactorEnabled(updates.getTwoFactorEnabled());
        }
        if (updates.getParentalControl() != null) {
            existingUser.setParentalControl(updates.getParentalControl());
        }

        return userRepository.save(existingUser);
    }


    // 6. Delete User
    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }


}
