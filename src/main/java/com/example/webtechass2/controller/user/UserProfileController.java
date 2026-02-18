package com.example.webtechass2.controller.user;

import com.example.webtechass2.model.user.ApiResponse;
import com.example.webtechass2.model.user.UserProfile;
import com.example.webtechass2.service.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserProfile>>> getAllUsers() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Users retrieved successfully", userService.getAllUsers()));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> getUserById(@PathVariable Long userId) {
        return userService.getUserById(userId)
                .map(u -> ResponseEntity.ok(new ApiResponse<>(true, "User found", u)))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ApiResponse<>(false, "User not found", null)));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<UserProfile>>> searchUsers(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) Integer minAge,
            @RequestParam(required = false) Integer maxAge) {

        // Note: Implementing minimal search logic using stream due to complex filter
        // reqs not yet in repo/service
        // Ideal: move this logic to service with Specification or custom query
        List<UserProfile> result = userService.getAllUsers().stream()
                .filter(u -> (username == null || u.getUsername().toLowerCase().contains(username.toLowerCase())))
                .filter(u -> (country == null || u.getCountry().equalsIgnoreCase(country)))
                .filter(u -> (minAge == null || u.getAge() >= minAge))
                .filter(u -> (maxAge == null || u.getAge() <= maxAge))
                .collect(Collectors.toList());

        return ResponseEntity.ok(new ApiResponse<>(true, "Search results", result));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserProfile>> createUser(@RequestBody UserProfile user) {
        UserProfile newUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "User profile created successfully", newUser));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> updateUser(@PathVariable Long userId,
            @RequestBody UserProfile userDetails) {
        UserProfile updatedUser = userService.updateUser(userId, userDetails);
        if (updatedUser != null) {
            return ResponseEntity.ok(new ApiResponse<>(true, "User updated successfully", updatedUser));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "User not found", null));
        }
    }

    @PatchMapping("/{userId}/status")
    public ResponseEntity<ApiResponse<UserProfile>> updateUserStatus(@PathVariable Long userId,
            @RequestParam boolean active) {
        Optional<UserProfile> userOptional = userService.getUserById(userId);
        if (userOptional.isPresent()) {
            UserProfile user = userOptional.get();
            user.setActive(active);
            UserProfile updatedUser = userService.createUser(user); // Save
            String status = active ? "activated" : "deactivated";
            return ResponseEntity.ok(new ApiResponse<>(true, "User " + status + " successfully", updatedUser));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "User not found", null));
        }
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long userId) {
        boolean removed = userService.deleteUser(userId);
        if (removed) {
            return ResponseEntity.ok(new ApiResponse<>(true, "User deleted successfully", null));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "User not found", null));
        }
    }
}
