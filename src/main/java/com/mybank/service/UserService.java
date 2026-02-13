package com.mybank.service;

import com.mybank.model.User;
import com.mybank.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // LOGIN
    public User login(String email, String password) {
        User user = userRepository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    // REGISTER
    public void register(User user) {
        user.setBalance(0);
        userRepository.save(user);
    }

    // ✅ ADD THIS METHOD (FIXES YOUR ERROR)
    public void update(User user) {
        userRepository.save(user);
    }
}