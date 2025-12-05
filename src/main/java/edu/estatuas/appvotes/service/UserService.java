package edu.estatuas.appvotes.service;

import edu.estatuas.appvotes.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import edu.estatuas.appvotes.model.User;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    @Lazy
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String email) {
        User databaseUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found: " + email));

        return org.springframework.security.core.userdetails.User.builder()
                .username(databaseUser.getEmail())
                .password(databaseUser.getPassword())
                .authorities(new ArrayList<>())
                .build();
    }

    public User registerUser(String email, String password) {
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("This email already exists");
        }

        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setHasVoted(false);

        return userRepository.save(user);
    }

    public boolean hasVoted(String email) {
        return userRepository.findByEmail(email)
                .map(User::getHasVoted)
                .orElse(false);
    }

    public void setUserVoted(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setHasVoted(true);
        user.setVoteDate(LocalDateTime.now());
        userRepository.save(user);
    }
}
