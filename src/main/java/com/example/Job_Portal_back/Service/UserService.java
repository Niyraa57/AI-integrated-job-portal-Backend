package com.example.Job_Portal_back.Service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Job_Portal_back.Entity.User;
import com.example.Job_Portal_back.Repo.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User register(User user) {
        return userRepository.save(user);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}