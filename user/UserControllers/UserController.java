package com.playgalaxy.user.UserControllers;

import org.springframework.web.bind.annotation.*;

import com.playgalaxy.user.UserModel.User;
import com.playgalaxy.user.UserService.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // Constructor Injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 1. Register User (POST)
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

    // 2. Get All Users (GET)
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // 3. Get User By ID (GET)
    @GetMapping("/{id}")
    public User getUserById(@PathVariable String id) {
        return userService.getUserById(id);
    }

    // 4. Update User (PUT)
    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable String id,
            @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    // 5. Partial Update User (PATCH)
    @PatchMapping("/{id}")
    public User patchUser(
            @PathVariable String id,
            @RequestBody User updates) {
        return userService.patchUser(id, updates);
    }

    // 6. Delete User (DELETE)
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable String id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }
}
