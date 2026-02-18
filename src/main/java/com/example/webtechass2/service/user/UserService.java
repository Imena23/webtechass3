package com.example.webtechass2.service.user;

import com.example.webtechass2.model.user.UserProfile;
import com.example.webtechass2.repository.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<UserProfile> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<UserProfile> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<UserProfile> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public Optional<UserProfile> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public UserProfile createUser(UserProfile user) {
        return userRepository.save(user);
    }

    public UserProfile updateUser(Long id, UserProfile userDetails) {
        Optional<UserProfile> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            UserProfile user = userOptional.get();
            user.setUsername(userDetails.getUsername());
            user.setEmail(userDetails.getEmail());
            user.setFullName(userDetails.getFullName());
            user.setAge(userDetails.getAge());
            user.setCountry(userDetails.getCountry());
            user.setBio(userDetails.getBio());
            user.setActive(userDetails.isActive());
            return userRepository.save(user);
        }
        return null; // Or throw exception
    }

    public boolean deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
