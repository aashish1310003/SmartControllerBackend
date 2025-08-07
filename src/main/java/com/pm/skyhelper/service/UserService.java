package com.pm.skyhelper.service;

import com.pm.skyhelper.exception.UserNotFoundException;
import com.pm.skyhelper.model.User;
import com.pm.skyhelper.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User getUser(String userId) {
        return userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User Not Found with this Id "+userId));
    }
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findUsersByEmail(email);
    }
    public User saveUser(User user) {
        return userRepository.save(user);
    }
}
