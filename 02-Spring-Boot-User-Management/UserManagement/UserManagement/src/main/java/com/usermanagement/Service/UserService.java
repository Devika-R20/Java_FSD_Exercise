package com.usermanagement.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.usermanagement.DTO.UserRequest;
import com.usermanagement.model.User;

@Service
public class UserService {

    private final Map<String, User> users = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    // Add user
    public User addUser(UserRequest request) {

        boolean emailExists = users.values().stream()
                .anyMatch(user -> user.getEmail().equalsIgnoreCase(request.getEmail()));

        if (emailExists) {
            throw new IllegalArgumentException("Email already exists");
        }

        boolean usernameExists = users.values().stream()
                .anyMatch(user -> user.getUsername().equalsIgnoreCase(request.getUsername()));

        if (usernameExists) {
            throw new IllegalArgumentException("Username already exists");
        }

        User user = new User();

        user.setId(String.valueOf(counter.getAndIncrement()));
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setUsername(request.getUsername());

        // Demo only: use password hashing before production use.
        user.setPassword(request.getPassword());

        user.setRole(request.getRole());
        user.setActive(true);

        users.put(user.getId(), user);

        return user;
    }

    // Get all users
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    // Get user by ID
    public User getUserById(String id) {
        User user = users.get(id);

        if (user == null) {
            throw new NoSuchElementException("User not found");
        }

        return user;
    }

    // Update user
    public User updateUser(String id, UserRequest request) {

        User user = getUserById(id);

        boolean emailExists = users.values().stream()
                .anyMatch(existing ->
                        !existing.getId().equals(id)
                        && existing.getEmail().equalsIgnoreCase(request.getEmail()));

        if (emailExists) {
            throw new IllegalArgumentException("Email already exists");
        }

        boolean usernameExists = users.values().stream()
                .anyMatch(existing ->
                        !existing.getId().equals(id)
                        && existing.getUsername().equalsIgnoreCase(request.getUsername()));

        if (usernameExists) {
            throw new IllegalArgumentException("Username already exists");
        }

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        return user;
    }

    // Delete user
    public void deleteUser(String id) {
        if (users.remove(id) == null) {
            throw new NoSuchElementException("User not found");
        }
    }

    // Search user by username
    public User getUserByUsername(String username) {

        return users.values().stream()
                .filter(user -> user.getUsername().equalsIgnoreCase(username))
                .findFirst()
                .orElseThrow(() ->
                        new NoSuchElementException("User not found"));
    }

    // Activate or deactivate user
    public User updateUserStatus(String id, boolean active) {

        User user = getUserById(id);
        user.setActive(active);

        return user;
    }
}